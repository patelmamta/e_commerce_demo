package org.example.enums;

import lombok.Getter;

@Getter
public enum OrderStatus {
    PENDING("waiting for description"),
    CONFIRMED("Order confirmed"),
    SHIPPED("Order dispatched"),
    DELIVERED("Order delivered"),
    CANCELLED("Order cancelled");

    private final String description;

    OrderStatus(String description) {
        this.description = description;
    }
}
