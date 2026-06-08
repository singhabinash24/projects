package com.orderflow.pipeline;

import com.orderflow.pipeline.model.RequestRecord;
import com.orderflow.pipeline.service.TimelineExporter;
import org.junit.jupiter.api.Test;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertTrue;

class TimelineExporterTest {

    @Test
    void shouldGenerateTimeline()
            throws Exception {

        RequestRecord request =
                new RequestRecord();

        request.setRequest_id(
                "REQ-100");

        request.setCreated_at(
                "2025-01-01T10:00:00Z");

        request.setCustomer_id(
                "C-100");

        request.setAction(
                "CREATE_ORDER");

        request.setPayload(
                "item=laptop");

        request.setStage(
                "VALIDATED");

        Path temp =
                Files.createTempFile(
                        "timeline",
                        ".txt");

        new TimelineExporter()
                .export(
                        List.of(request),
                        temp);

        String content =
                Files.readString(temp);

        assertTrue(
                content.contains(
                        "REQ-100"));

        assertTrue(
                content.contains(
                        "CREATE_ORDER"));
    }
}