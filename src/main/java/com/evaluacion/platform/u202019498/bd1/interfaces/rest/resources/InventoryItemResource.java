package com.evaluacion.platform.u202019498.bd1.interfaces.rest.resources;

import com.evaluacion.platform.u202019498.bd1.domain.model.aggregates.InventoryItem;

public record InventoryItemResource(
    Long id,
    String coupaProductId,
    String status,
    Double minimumQuantity,
    Double availableQuantity,
    Double reservedQuantity,
    Double pendingSupplyQuantity
) {
    public static InventoryItemResource fromDomain(InventoryItem inventoryItem) {
        return new InventoryItemResource(
            inventoryItem.getId(),
            inventoryItem.getCoupaProductId().getValue(),
            inventoryItem.getStatus().name(),
            inventoryItem.getMinimumQuantity(),
            inventoryItem.getAvailableQuantity(),
            inventoryItem.getReservedQuantity(),
            inventoryItem.getPendingSupplyQuantity()
        );
    }
}

