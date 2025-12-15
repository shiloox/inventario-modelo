package com.evaluacion.platform.u202019498.bd3.application.acl;

import com.evaluacion.platform.u202019498.bd1.domain.model.aggregates.InventoryItem;
import com.evaluacion.platform.u202019498.bd1.infrastructure.persistence.jpa.repositories.InventoryItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

// Anti-Corruption Layer: permite a bd3 actualizar el status de InventoryItems de bd1 sin acoplamiento directo
@Component
@RequiredArgsConstructor
public class InventoryItemStatusUpdateACL {
    private final InventoryItemRepository inventoryItemRepository;

    public Optional<InventoryItem> findInventoryItemByCoupaProductId(String coupaProductId) {
        return inventoryItemRepository.findByCoupaProductIdValue(coupaProductId);
    }

    @Transactional
    public InventoryItem updateInventoryItemStatus(InventoryItem inventoryItem) {
        return inventoryItemRepository.save(inventoryItem);
    }
}

