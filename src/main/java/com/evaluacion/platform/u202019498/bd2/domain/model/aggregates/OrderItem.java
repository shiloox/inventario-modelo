package com.evaluacion.platform.u202019498.bd2.domain.model.aggregates;

import com.evaluacion.platform.u202019498.bd2.domain.model.enums.OrderItemStatus;
import com.evaluacion.platform.u202019498.bd2.domain.model.valueobjects.CoupaProductId;
import com.evaluacion.platform.u202019498.shared.domain.model.aggregates.AuditableAbstractAggregateRoot;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;

import java.time.LocalDateTime;

@Entity
@Table(name = "order_items", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"order_id", "coupa_product_id"})
})
@Getter
public class OrderItem extends AuditableAbstractAggregateRoot<OrderItem> {
    @NotNull
    @Column(name = "order_id", nullable = false)
    private Long orderId;

    @Embedded
    @AttributeOverride(name = "value", column = @Column(name = "coupa_product_id", nullable = false))
    private CoupaProductId coupaProductId;

    @NotNull
    @Column(nullable = false)
    private Double requestedQuantity;

    @Enumerated(EnumType.STRING)
    @NotNull
    @Column(nullable = false)
    private OrderItemStatus status;

    @NotNull
    @Column(nullable = false)
    private LocalDateTime orderedAt;

    protected OrderItem() {
    }

    public OrderItem(Long orderId, CoupaProductId coupaProductId, Double requestedQuantity, LocalDateTime orderedAt) {
        if (orderId == null || orderId <= 0) {
            throw new IllegalArgumentException("Order ID must be greater than zero");
        }
        if (requestedQuantity == null || requestedQuantity <= 0) {
            throw new IllegalArgumentException("Requested quantity must be greater than zero");
        }
        if (orderedAt == null) {
            throw new IllegalArgumentException("Ordered at cannot be null");
        }
        if (orderedAt.isAfter(LocalDateTime.now())) {
            throw new IllegalArgumentException("Ordered at cannot be greater than current date");
        }
        
        this.orderId = orderId;
        this.coupaProductId = coupaProductId;
        this.requestedQuantity = requestedQuantity;
        this.orderedAt = orderedAt;
        this.status = OrderItemStatus.READY_FOR_DISPATCH; // Se actualizará según la lógica de negocio
    }

    public void setStatus(OrderItemStatus status) {
        this.status = status;
    }
}

