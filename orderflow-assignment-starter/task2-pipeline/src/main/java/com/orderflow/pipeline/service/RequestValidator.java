package com.orderflow.pipeline.service;

import com.orderflow.pipeline.model.RequestRecord;

import java.time.Instant;
import java.util.Set;

public class RequestValidator {

    private static final Set<String> ACTIONS =
            Set.of(
                    "CREATE_ORDER",
                    "CANCEL_ORDER",
                    "UPDATE_ADDRESS");

    public boolean validate(
            RequestRecord request) {

        try {

            if (request.getRequest_id() == null
                    || request.getRequest_id().isBlank()) {

                request.setRejection_reason(
                        "Missing request_id");

                return false;
            }

            if (request.getCustomer_id() == null
                    || request.getCustomer_id().isBlank()) {

                request.setRejection_reason(
                        "Missing customer_id");

                return false;
            }

            Instant.parse(
                    request.getCreated_at());

            if (!ACTIONS.contains(
                    request.getAction())) {

                request.setRejection_reason(
                        "Invalid action");

                return false;
            }

            if ("CANCEL_ORDER".equals(
                    request.getAction())
                    && !request.getPayload()
                    .contains("order_id=")) {

                request.setRejection_reason(
                        "Missing order_id");

                return false;
            }

            return true;

        } catch (Exception e) {

            request.setRejection_reason(
                    e.getMessage());

            return false;
        }
    }
}