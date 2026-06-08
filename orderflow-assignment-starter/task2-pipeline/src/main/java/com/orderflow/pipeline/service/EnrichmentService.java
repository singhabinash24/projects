package com.orderflow.pipeline.service;

import com.orderflow.pipeline.model.RequestRecord;

public class EnrichmentService {

    public void enrich(
            RequestRecord request,
            boolean valid) {

        request.setStage(
                valid
                        ? "VALIDATED"
                        : "REJECTED");
    }
}