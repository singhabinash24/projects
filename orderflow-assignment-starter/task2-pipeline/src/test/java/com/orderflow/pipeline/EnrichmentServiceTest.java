package com.orderflow.pipeline;

import com.orderflow.pipeline.model.RequestRecord;
import com.orderflow.pipeline.service.EnrichmentService;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class EnrichmentServiceTest {

    @Test
    void shouldMarkValidated() {

        RequestRecord request =
                new RequestRecord();

        EnrichmentService service =
                new EnrichmentService();

        service.enrich(
                request,
                true);

        assertEquals(
                "VALIDATED",
                request.getStage());
    }

    @Test
    void shouldMarkRejected() {

        RequestRecord request =
                new RequestRecord();

        EnrichmentService service =
                new EnrichmentService();

        service.enrich(
                request,
                false);

        assertEquals(
                "REJECTED",
                request.getStage());
    }
}