package com.orderflow.workflow;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.orderflow.workflow.model.OrderEvent;
import com.orderflow.workflow.model.WorkflowDefinition;
import com.orderflow.workflow.service.*;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class WorkflowMain {

    public static void main(String[] args) throws Exception {

        if (args.length < 6) {
            System.out.println("""
                    Usage:
                    java -jar workflow.jar
                    --events order-events.csv
                    --definition workflow-definition.json
                    --out-dir out
                    """);
            return;
        }

        String eventsFile = args[1];
        String definitionFile = args[3];
        String outDir = args[5];

        Files.createDirectories(Path.of(outDir));

        ObjectMapper mapper = new ObjectMapper();

        WorkflowDefinition definition =
                mapper.readValue(
                        Path.of(definitionFile).toFile(),
                        WorkflowDefinition.class);

        System.out.println(
                "Loaded workflow definition with "
                        + definition.getTransitions().size()
                        + " transitions");

        CsvEventReader reader =
                new CsvEventReader();

        List<OrderEvent> events =
                reader.read(eventsFile);

        AuditWriter auditWriter =
                new AuditWriter(
                        Path.of(
                                outDir,
                                "workflow-audit.jsonl"));

        InvalidEventLogger invalidLogger =
                new InvalidEventLogger(
                        Path.of(
                                outDir,
                                "invalid-events.log"));

        WorkflowEngine engine =
                new WorkflowEngine(
                        definition);

        engine.processEvents(
                events,
                auditWriter,
                invalidLogger);

        auditWriter.close();
        invalidLogger.close();

        System.out.println(
                "Processed "
                        + engine.getOrders().size()
                        + " orders");

        WorkflowReportGenerator reportGenerator =
                new WorkflowReportGenerator();

        reportGenerator.generate(
                engine.getOrders(),
                Path.of(
                        outDir,
                        "workflow-report.xlsx"));

        AnomalyWriter anomalyWriter =
                new AnomalyWriter();

        anomalyWriter.write(
                engine.getAnomalies(),
                Path.of(
                        outDir,
                        "anomalies.md"));

        HighlightsGenerator highlights =
                new HighlightsGenerator();

        highlights.generate(
                engine.getOrders(),
                Path.of(
                        outDir,
                        "highlights.md"));
    }
}