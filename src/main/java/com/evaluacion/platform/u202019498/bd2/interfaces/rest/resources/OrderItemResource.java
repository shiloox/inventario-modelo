package com.evaluacion.platform.u202019498.bd2.interfaces.rest.resources;

import com.evaluacion.platform.u202019498.bd2.domain.model.aggregates.OrderItem;

import java.time.LocalDateTime;

public record OrderItemResource(
    Long id,
    Long orderId,
    String coupaProductId,
    Double requestedQuantity,
    String status,
    LocalDateTime orderedAt
) {
    public static OrderItemResource fromDomain(OrderItem orderItem) {
        return new OrderItemResource(
            orderItem.getId(),
            orderItem.getOrderId(),
            orderItem.getCoupaProductId().getValue(),
            orderItem.getRequestedQuantity(),
            orderItem.getStatus().name(),
            orderItem.getOrderedAt()
        );
    }
}

