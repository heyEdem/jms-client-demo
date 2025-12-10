package com.ti.jmsclientdemo;

import java.math.BigDecimal;
import java.time.Instant;

public record Order(
    String orderId,
    String customerId,
    BigDecimal amount,
    OrderStatus status,
    Instant timestamp) {

    public enum OrderStatus {
        PENDING,
        PROCESSING,
        COMPLETED,
        FAILED
    }

}