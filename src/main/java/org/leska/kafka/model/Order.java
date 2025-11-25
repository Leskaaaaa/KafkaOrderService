package org.leska.kafka.model;

public record Order(
        String orderId,
        String product,
        Integer quantity
) {
}
