package com.orderflow.pipeline;

import com.orderflow.pipeline.model.RequestRecord;
import com.orderflow.pipeline.service.RequestValidator;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RequestValidatorTest {

    @Test
    void shouldRejectMissingCustomerId() {

        RequestRecord request =
                new RequestRecord();

        request.setRequest_id("REQ-1");
        request.setCreated_at("2025-01-01T10:00:00Z");
        request.setCustomer_id("");
        request.setAction("CREATE_ORDER");
        request.setPayload("item=laptop");

        RequestValidator validator =
                new RequestValidator();

        boolean valid =
                validator.validate(request);

        assertFalse(valid);

        assertEquals(
                "Missing customer_id",
                request.getRejection_reason());
    }

    @Test
    void shouldAcceptValidRequest() {

        RequestRecord request =
                new RequestRecord();

        request.setRequest_id("REQ-2");
        request.setCreated_at("2025-01-01T10:00:00Z");
        request.setCustomer_id("C-1");
        request.setAction("CREATE_ORDER");
        request.setPayload("item=laptop");

        RequestValidator validator =
                new RequestValidator();

        assertTrue(
                validator.validate(request));
    }

    @Test
    void shouldRejectCancelWithoutOrderId() {

        RequestRecord request =
                new RequestRecord();

        request.setRequest_id("REQ-10");
        request.setCreated_at("2025-01-01T10:00:00Z");
        request.setCustomer_id("C-1");
        request.setAction("CANCEL_ORDER");
        request.setPayload("cancel");

        RequestValidator validator =
                new RequestValidator();

        assertFalse(
                validator.validate(request));

        assertEquals(
                "Missing order_id",
                request.getRejection_reason());
    }
}