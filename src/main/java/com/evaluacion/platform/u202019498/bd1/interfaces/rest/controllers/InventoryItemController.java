package com.evaluacion.platform.u202019498.bd1.interfaces.rest.controllers;

import com.evaluacion.platform.u202019498.bd1.application.services.InventoryItemService;
import com.evaluacion.platform.u202019498.bd1.domain.model.aggregates.InventoryItem;
import com.evaluacion.platform.u202019498.bd1.interfaces.rest.resources.CreateInventoryItemRequest;
import com.evaluacion.platform.u202019498.bd1.interfaces.rest.resources.InventoryItemResource;
import com.evaluacion.platform.u202019498.bd1.interfaces.rest.transform.InventoryItemAssembler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/inventory-items")
@RequiredArgsConstructor
@Tag(name = "Inventory Items", description = "API for managing inventory items")
public class InventoryItemController {
    private final InventoryItemService inventoryItemService;

    @PostMapping
    @Operation(summary = "Create an inventory item", description = "Creates a new inventory item")
    public ResponseEntity<InventoryItemResource> createInventoryItem(
            @Valid @RequestBody CreateInventoryItemRequest request) {
        InventoryItem inventoryItem = inventoryItemService.createInventoryItem(
                request.coupaProductId(),
                request.minimumQuantity(),
                request.availableQuantity()
        );
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(InventoryItemAssembler.toResource(inventoryItem));
    }
}

