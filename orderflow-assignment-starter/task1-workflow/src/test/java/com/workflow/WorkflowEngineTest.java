package com.workflow;

import com.orderflow.workflow.model.OrderEvent;
import com.orderflow.workflow.model.Transition;
import com.orderflow.workflow.model.WorkflowDefinition;
import com.orderflow.workflow.service.WorkflowEngine;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class WorkflowEngineTest {

    @Test
    void validTransition() throws Exception {

        WorkflowDefinition def =
                new WorkflowDefinition();

        Transition t =
                new Transition();

        t.setFrom("RECEIVED");
        t.setOn("VALIDATE_OK");
        t.setTo("VALIDATED");

        def.setTransitions(List.of(t));

        WorkflowEngine engine =
                new WorkflowEngine(def);

        assertNotNull(engine);
    }

    @Test
    void orderEventCreation() {

        OrderEvent e =
                new OrderEvent();

        e.setOrderId("ORD-1");

        e.setTimestamp(
                Instant.now());

        assertEquals(
                "ORD-1",
                e.getOrderId());
    }
}