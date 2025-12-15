package com.evaluacion.platform.u202019498.bd1.interfaces.rest.resources;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record CreateInventoryItemRequest(
    @NotBlank(message = "Coupa product ID is required")
    String coupaProductId,
    
    @NotNull(message = "Minimum quantity is required")
    @Positive(message = "Minimum quantity must be greater than zero")
    Double minimumQuantity,
    
    @NotNull(message = "Available quantity is required")
    @Positive(message = "Available quantity must be greater than zero")
    Double availableQuantity
) {
}

