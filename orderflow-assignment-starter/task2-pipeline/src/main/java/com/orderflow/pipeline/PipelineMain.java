package com.orderflow.pipeline;

import com.orderflow.pipeline.model.JsonlReader;
import com.orderflow.pipeline.model.RequestRecord;
import com.orderflow.pipeline.service.*;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class PipelineMain {

    public static void main(String[] args)
            throws Exception {

        String input =
                args[1];

        String outDir =
                args[3];

        Files.createDirectories(
                Path.of(outDir));

        JsonlReader reader =
                new JsonlReader();

        List<RequestRecord> requests =
                reader.read(
                        Path.of(input),
                        Path.of(
                                outDir,
                                "parse-errors.log"));

        RequestValidator validator =
                new RequestValidator();

        EnrichmentService enrichment =
                new EnrichmentService();

        for (RequestRecord request :
                requests) {

            boolean valid =
                    validator.validate(
                            request);

            enrichment.enrich(
                    request,
                    valid);
        }

        new TimelineExporter()
                .export(
                        requests,
                        Path.of(
                                outDir,
                                "request-timeline.txt"));

        new PipelineReportGenerator()
                .generate(
                        requests,
                        Path.of(
                                outDir,
                                "pipeline-summary.xlsx"));

        new RejectionReportGenerator()
                .generate(
                        requests,
                        Path.of(
                                outDir,
                                "rejections.md"));

        System.out.println(
                "Processed "
                        + requests.size()
                        + " requests");
    }
}