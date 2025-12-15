package com.evaluacion.platform.u202019498.bd1.application.services;

import com.evaluacion.platform.u202019498.bd1.domain.model.aggregates.InventoryItem;
import com.evaluacion.platform.u202019498.bd1.domain.model.valueobjects.CoupaProductId;
import com.evaluacion.platform.u202019498.bd1.infrastructure.persistence.jpa.repositories.InventoryItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

// Servicio que crea nuevos items de inventario
@Service
@RequiredArgsConstructor
public class InventoryItemService {
    private final InventoryItemRepository inventoryItemRepository;
    private final ApplicationEventPublisher eventPublisher;

    // Crea un nuevo item de inventario
    @Transactional
    public InventoryItem createInventoryItem(String coupaProductIdValue, Double minimumQuantity, Double availableQuantity) {
        // Convierte el texto a un objeto válido (verifica que sea un UUID correcto)
        CoupaProductId coupaProductId = CoupaProductId.of(coupaProductIdValue);
        
        // Verifica que no exista otro item con el mismo ID de producto
        if (inventoryItemRepository.findByCoupaProductIdValue(coupaProductIdValue).isPresent()) {
            throw new IllegalArgumentException("An inventory item with the same coupa product ID already exists");
        }
        
        // Crea el nuevo item de inventario
        InventoryItem inventoryItem = new InventoryItem(coupaProductId, minimumQuantity, availableQuantity);
        InventoryItem saved = inventoryItemRepository.save(inventoryItem);
        
        // Envía los eventos que el item haya generado (por ejemplo, si bajó del mínimo)
        saved.domainEvents().forEach(eventPublisher::publishEvent);
        
        return saved;
    }
}

