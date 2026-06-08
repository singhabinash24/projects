package com.orderflow.workflow.service;

import com.orderflow.workflow.model.OrderContext;
import com.orderflow.workflow.model.OrderEvent;

import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.util.Comparator;
import java.util.Map;

public class HighlightsGenerator {

    public void generate(
            Map<String, OrderContext> orders,
            Path file) throws Exception {

        StringBuilder sb = new StringBuilder();

        orders.values()
                .stream()
                .sorted(
                        Comparator.comparingLong(this::duration)
                                .reversed())
                .limit(5)
                .forEach(order -> {

                    sb.append("# ")
                            .append(order.getOrderId())
                            .append("\n\n");

                    sb.append("State: ")
                            .append(order.getCurrentState())
                            .append("\n");

                    sb.append("Duration Minutes: ")
                            .append(duration(order))
                            .append("\n\n");

                    int count = 1;

                    for (OrderEvent e :
                            order.getEventHistory()) {

                        if (count > 3)
                            break;

                        sb.append("Critical Step ")
                                .append(count++)
                                .append("\n");

                        sb.append("Event: ")
                                .append(e.getEventType())
                                .append("\n");

                        sb.append("Timestamp: ")
                                .append(e.getTimestamp())
                                .append("\n");

                        sb.append("Why: Workflow advanced.\n\n");
                    }
                });

        Files.writeString(file, sb.toString());
    }

    private long duration(
            OrderContext context) {

        return Duration.between(
                        context.getFirstEventTime(),
                        context.getLastEventTime())
                .toMinutes();
    }
}