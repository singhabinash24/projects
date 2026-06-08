package com.orderflow.pipeline.service;

import com.orderflow.pipeline.model.RequestRecord;

import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Instant;
import java.util.List;

public class TimelineExporter {

    public void export(
            List<RequestRecord> requests,
            Path file)
            throws Exception {

        StringBuilder sb =
                new StringBuilder();

        HindiTranslator translator =
                new HindiTranslator();

        int index = 1;

        for (RequestRecord request :
                requests) {

            if (!"VALIDATED".equals(
                    request.getStage())) {

                continue;
            }

            Instant created =
                    Instant.parse(
                            request.getCreated_at());

            sb.append(index++)
                    .append("\n");

            sb.append(
                            request.getRequest_id())
                    .append(" | ")
                    .append(
                            request.getCreated_at())
                    .append("\n");

            sb.append(created)
                    .append(" --> ")
                    .append(
                            created.plusSeconds(5))
                    .append("\n");

            sb.append(
                            request.getAction())
                    .append(" for customer ")
                    .append(
                            request.getCustomer_id())
                    .append(": payload processed.")
                    .append("\n");

            sb.append(
                            translator.translate(
                                    request.getAction()))
                    .append("\n\n");
        }

        Files.writeString(
                file,
                sb.toString());
    }
}