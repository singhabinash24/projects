package com.orderflow.workflow.model;

public class AuditRecord {

    private String orderId;
    private String from;
    private String to;
    private String eventType;
    private String timestamp;

    public AuditRecord() {
    }

    public AuditRecord(
            String orderId,
            String from,
            String to,
            String eventType,
            String timestamp) {

        this.orderId = orderId;
        this.from = from;
        this.to = to;
        this.eventType = eventType;
        this.timestamp = timestamp;
    }

    public String getOrderId() {
        return orderId;
    }

    public String getFrom() {
        return from;
    }

    public String getTo() {
        return to;
    }

    public String getEventType() {
        return eventType;
    }

    public String getTimestamp() {
        return timestamp;
    }
}