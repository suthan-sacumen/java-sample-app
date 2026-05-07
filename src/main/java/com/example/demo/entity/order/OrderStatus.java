package com.example.demo.entity.order;

/**
 * Represents the lifecycle states of an order within the order management microservice.
 * Transitions are governed by the OrderStateMachine to ensure valid state progressions.
 */
public enum OrderStatus {

    PENDING("Order has been created but not yet confirmed"),
    CONFIRMED("Order has been confirmed and is awaiting processing"),
    PROCESSING("Order is being prepared for shipment"),
    SHIPPED("Order has been dispatched to the carrier"),
    DELIVERED("Order has been successfully delivered to the customer"),
    CANCELLED("Order has been cancelled before shipment"),
    RETURNED("Order has been returned by the customer after delivery");

    private final String description;

    OrderStatus(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }

    /**
     * Determines whether this status represents a terminal state from which
     * no further transitions are allowed.
     *
     * @return true if the status is terminal, false otherwise
     */
    public boolean isTerminal() {
        return this == DELIVERED || this == CANCELLED || this == RETURNED;
    }

    /**
     * Determines whether the order can be modified in this status.
     *
     * @return true if modifications are allowed, false otherwise
     */
    public boolean isModifiable() {
        return this == PENDING || this == CONFIRMED;
    }
}