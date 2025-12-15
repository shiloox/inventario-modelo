package com.evaluacion.platform.u202019498.bd2.interfaces.rest.resources;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Positive;

import java.time.LocalDateTime;

public record CreateOrderItemRequest(
    @NotBlank(message = "Coupa product ID is required")
    String coupaProductId,
    
    @NotNull(message = "Requested quantity is required")
    @Positive(message = "Requested quantity must be greater than zero")
    Double requestedQuantity,
    
    @NotNull(message = "Ordered at is required")
    @PastOrPresent(message = "Ordered at cannot be in the future")
    LocalDateTime orderedAt
) {
}

