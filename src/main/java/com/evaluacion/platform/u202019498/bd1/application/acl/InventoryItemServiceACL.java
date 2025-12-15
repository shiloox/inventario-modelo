package com.evaluacion.platform.u202019498.bd1.application.acl;

import com.evaluacion.platform.u202019498.bd1.domain.model.aggregates.InventoryItem;
import com.evaluacion.platform.u202019498.bd1.infrastructure.persistence.jpa.repositories.InventoryItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

// Permite que otros módulos (como BD2) busquen items de inventario sin acceder directamente
@Component
@RequiredArgsConstructor
public class InventoryItemServiceACL {
    private final InventoryItemRepository inventoryItemRepository;

    // Busca un item de inventario por su ID de producto
    public Optional<InventoryItem> findInventoryItemByCoupaProductId(String coupaProductId) {
        return inventoryItemRepository.findByCoupaProductIdValue(coupaProductId);
    }
}

