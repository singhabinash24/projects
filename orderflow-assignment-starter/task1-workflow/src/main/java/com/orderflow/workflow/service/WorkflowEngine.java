package com.orderflow.workflow.service;

import com.orderflow.workflow.model.*;

import java.time.Duration;
import java.util.*;

public class WorkflowEngine {

    private static final Set<String> TERMINAL_STATES =
            Set.of(
                    "COMPLETED",
                    "FAILED",
                    "CANCELLED");

    private final Map<String, Map<String, String>>
            transitionMap = new HashMap<>();

    private final Map<String, OrderContext>
            orders = new HashMap<>();

    private final List<String>
            anomalies = new ArrayList<>();

    public WorkflowEngine(
            WorkflowDefinition definition) {

        buildTransitionMap(definition);
    }

    private void buildTransitionMap(
            WorkflowDefinition definition) {

        for (Transition transition :
                definition.getTransitions()) {

            transitionMap
                    .computeIfAbsent(
                            transition.getFrom(),
                            k -> new HashMap<>())
                    .put(
                            transition.getOn(),
                            transition.getTo());
        }
    }

    public void processEvents(
            List<OrderEvent> events,
            AuditWriter auditWriter,
            InvalidEventLogger invalidLogger)
            throws Exception {

        events.sort(
                Comparator.comparing(
                        OrderEvent::getTimestamp));

        for (OrderEvent event : events) {

            processEvent(
                    event,
                    auditWriter,
                    invalidLogger);
        }

        detectAnomalies();
    }

    private void processEvent(
            OrderEvent event,
            AuditWriter auditWriter,
            InvalidEventLogger invalidLogger)
            throws Exception {

        OrderContext context =
                orders.computeIfAbsent(
                        event.getOrderId(),
                        id -> {

                            OrderContext c =
                                    new OrderContext();

                            c.setOrderId(id);

                            c.setFirstEventTime(
                                    event.getTimestamp());

                            return c;
                        });

        context.incrementEventCount();

        context.getEventHistory().add(event);

        context.setLastEventTime(
                event.getTimestamp());

        if (context.isTerminal()) {

            invalidLogger.log(
                    event.getLineNumber(),
                    event.getOrderId(),
                    "Transition from terminal state");

            return;
        }

        String current =
                context.getCurrentState();

        String next =
                transitionMap
                        .getOrDefault(
                                current,
                                Collections.emptyMap())
                        .get(
                                event.getEventType());

        if (next == null) {

            invalidLogger.log(
                    event.getLineNumber(),
                    event.getOrderId(),
                    "Illegal transition");

            return;
        }

        auditWriter.write(
                new AuditRecord(
                        event.getOrderId(),
                        current,
                        next,
                        event.getEventType(),
                        event.getTimestamp().toString()));

        context.setCurrentState(next);

        if (TERMINAL_STATES.contains(next)) {

            context.setTerminal(true);
        }
    }

    private void detectAnomalies() {

        for (OrderContext context : orders.values()) {

            if (context.getEventCount() > 20) {

                anomalies.add(
                        context.getOrderId()
                                + " | More than 20 events");
            }

            if (!context.isTerminal()) {

                Duration duration =
                        Duration.between(
                                context.getFirstEventTime(),
                                context.getLastEventTime());

                if (duration.toHours() > 24) {

                    anomalies.add(
                            context.getOrderId()
                                    + " | In progress for >24h");
                }
            }

            if (context.isTerminal()
                    && context.getEventCount() > 15) {

                anomalies.add(
                        context.getOrderId()
                                + " | Excessive workflow activity");
            }
        }
    }

    public Map<String, OrderContext> getOrders() {
        return orders;
    }

    public List<String> getAnomalies() {
        return anomalies;
    }
}