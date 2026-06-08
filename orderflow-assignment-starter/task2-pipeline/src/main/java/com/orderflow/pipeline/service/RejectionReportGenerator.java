package com.orderflow.pipeline.service;

import com.orderflow.pipeline.model.RequestRecord;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class RejectionReportGenerator {

    public void generate(
            List<RequestRecord> requests,
            Path outputFile)
            throws Exception {

        StringBuilder sb =
                new StringBuilder();

        writeActionSection(
                sb,
                requests,
                "CREATE_ORDER");

        writeActionSection(
                sb,
                requests,
                "CANCEL_ORDER");

        writeActionSection(
                sb,
                requests,
                "UPDATE_ADDRESS");

        Files.writeString(
                outputFile,
                sb.toString());
    }

    private void writeActionSection(
            StringBuilder sb,
            List<RequestRecord> requests,
            String action) {

        sb.append("# ")
                .append(action)
                .append("\n\n");

        requests.stream()
                .filter(r ->
                        action.equals(
                                r.getAction()))
                .filter(r ->
                        "REJECTED".equals(
                                r.getStage()))
                .limit(3)
                .forEach(r -> {

                    sb.append(r.getRequest_id())
                            .append("\n");

                    sb.append("Reason: ")
                            .append(
                                    r.getRejection_reason())
                            .append("\n\n");
                });
    }
}