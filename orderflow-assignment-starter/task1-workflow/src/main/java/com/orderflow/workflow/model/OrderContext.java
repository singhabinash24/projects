package com.orderflow.workflow.model;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

public class OrderContext {

    private String orderId;

    private String currentState = "RECEIVED";

    private Instant firstEventTime;

    private Instant lastEventTime;

    private int eventCount;

    private boolean terminal;

    private List<OrderEvent> eventHistory = new ArrayList<>();

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public String getCurrentState() {
        return currentState;
    }

    public void setCurrentState(String currentState) {
        this.currentState = currentState;
    }

    public Instant getFirstEventTime() {
        return firstEventTime;
    }

    public void setFirstEventTime(Instant firstEventTime) {
        this.firstEventTime = firstEventTime;
    }

    public Instant getLastEventTime() {
        return lastEventTime;
    }

    public void setLastEventTime(Instant lastEventTime) {
        this.lastEventTime = lastEventTime;
    }

    public int getEventCount() {
        return eventCount;
    }

    public void incrementEventCount() {
        eventCount++;
    }

    public boolean isTerminal() {
        return terminal;
    }

    public void setTerminal(boolean terminal) {
        this.terminal = terminal;
    }

    public List<OrderEvent> getEventHistory() {
        return eventHistory;
    }
}