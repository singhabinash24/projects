package com.orderflow.workflow.model;

public class OrderReportRow {

    private final String orderId;
    private final String state;
    private final long durationMinutes;
    private final int eventCount;

    public OrderReportRow(
            String orderId,
            String state,
            long durationMinutes,
            int eventCount) {

        this.orderId = orderId;
        this.state = state;
        this.durationMinutes = durationMinutes;
        this.eventCount = eventCount;
    }

    public String getOrderId() {
        return orderId;
    }

    public String getState() {
        return state;
    }

    public long getDurationMinutes() {
        return durationMinutes;
    }

    public int getEventCount() {
        return eventCount;
    }
}