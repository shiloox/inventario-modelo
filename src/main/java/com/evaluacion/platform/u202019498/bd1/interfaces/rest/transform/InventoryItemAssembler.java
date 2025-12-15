package com.evaluacion.platform.u202019498.bd1.interfaces.rest.transform;

import com.evaluacion.platform.u202019498.bd1.domain.model.aggregates.InventoryItem;
import com.evaluacion.platform.u202019498.bd1.interfaces.rest.resources.InventoryItemResource;

public class InventoryItemAssembler {
    public static InventoryItemResource toResource(InventoryItem inventoryItem) {
        return InventoryItemResource.fromDomain(inventoryItem);
    }
}

