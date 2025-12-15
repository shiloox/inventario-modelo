package com.evaluacion.platform.u202019498.bd2.infrastructure.persistence.jpa.repositories;

import com.evaluacion.platform.u202019498.bd2.domain.model.aggregates.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {
    Optional<OrderItem> findByOrderIdAndCoupaProductIdValue(Long orderId, String coupaProductId);
}

