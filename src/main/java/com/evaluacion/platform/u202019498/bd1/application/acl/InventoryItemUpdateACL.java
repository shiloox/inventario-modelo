package com.evaluacion.platform.u202019498.bd1.application.acl;

import com.evaluacion.platform.u202019498.bd1.domain.model.aggregates.InventoryItem;
import com.evaluacion.platform.u202019498.bd1.infrastructure.persistence.jpa.repositories.InventoryItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

// Permite que otros módulos (como BD2) actualicen items de inventario cuando procesan órdenes
@Component
@RequiredArgsConstructor
public class InventoryItemUpdateACL {
    private final InventoryItemRepository inventoryItemRepository;
    private final ApplicationEventPublisher eventPublisher;

    // Busca un item de inventario por su ID de producto
    public Optional<InventoryItem> findInventoryItemByCoupaProductId(String coupaProductId) {
        return inventoryItemRepository.findByCoupaProductIdValue(coupaProductId);
    }

    // Guarda los cambios del item y envía los eventos que haya generado
    @Transactional
    public InventoryItem updateInventoryItem(InventoryItem inventoryItem) {
        InventoryItem saved = inventoryItemRepository.save(inventoryItem);
        
        // Envía los eventos (por ejemplo, si la cantidad bajó del mínimo)
        saved.domainEvents().forEach(eventPublisher::publishEvent);
        
        return saved;
    }
}

