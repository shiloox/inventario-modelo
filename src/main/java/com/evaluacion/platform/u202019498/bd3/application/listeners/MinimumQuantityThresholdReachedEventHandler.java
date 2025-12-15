package com.evaluacion.platform.u202019498.bd3.application.listeners;

import com.evaluacion.platform.u202019498.bd1.domain.model.events.MinimumQuantityThresholdReachedEvent;
import com.evaluacion.platform.u202019498.bd3.application.acl.InventoryItemStatusUpdateACL;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

// Procesa el evento que se genera cuando un item de inventario baja del mínimo
@Slf4j
@Component
@RequiredArgsConstructor
public class MinimumQuantityThresholdReachedEventHandler {
    private final InventoryItemStatusUpdateACL inventoryItemStatusUpdateACL;

    // Se ejecuta cuando un item de inventario emite el evento de que bajó del mínimo
    @Async
    @EventListener
    @Transactional
    public void handle(MinimumQuantityThresholdReachedEvent event) {
        String coupaProductId = event.coupaProductId().getValue();
        Double requestedSupplyQuantity = event.requestedSupplyQuantity();
        
        // Muestra un mensaje en el log indicando que se necesita pedir más producto
        log.info("SCM: A supply order is needed for the product with SKU {} at least {} units", 
                coupaProductId, requestedSupplyQuantity);
        
        // Cambia el estado del item a "por debajo del umbral" (comunica con BD1)
        inventoryItemStatusUpdateACL.findInventoryItemByCoupaProductId(coupaProductId)
                .ifPresent(inventoryItem -> {
                    inventoryItem.markAsBelowThreshold();
                    inventoryItemStatusUpdateACL.updateInventoryItemStatus(inventoryItem);
                });
    }
}

