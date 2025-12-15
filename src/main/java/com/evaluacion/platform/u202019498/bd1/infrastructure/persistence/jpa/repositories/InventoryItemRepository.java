package com.evaluacion.platform.u202019498.bd1.infrastructure.persistence.jpa.repositories;

import com.evaluacion.platform.u202019498.bd1.domain.model.aggregates.InventoryItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface InventoryItemRepository extends JpaRepository<InventoryItem, Long> {
    Optional<InventoryItem> findByCoupaProductIdValue(String coupaProductId);
}

