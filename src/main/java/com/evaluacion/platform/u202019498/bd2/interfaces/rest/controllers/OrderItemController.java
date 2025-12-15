package com.evaluacion.platform.u202019498.bd2.interfaces.rest.controllers;

import com.evaluacion.platform.u202019498.bd2.application.services.OrderItemService;
import com.evaluacion.platform.u202019498.bd2.domain.model.aggregates.OrderItem;
import com.evaluacion.platform.u202019498.bd2.interfaces.rest.resources.CreateOrderItemRequest;
import com.evaluacion.platform.u202019498.bd2.interfaces.rest.resources.OrderItemResource;
import com.evaluacion.platform.u202019498.bd2.interfaces.rest.transform.OrderItemAssembler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/orders/{orderId}/items")
@RequiredArgsConstructor
@Tag(name = "Order Items", description = "API for managing order items")
public class OrderItemController {
    private final OrderItemService orderItemService;

    @PostMapping
    @Operation(summary = "Create an order item", description = "Creates a new order item for the specified order")
    public ResponseEntity<OrderItemResource> createOrderItem(
            @PathVariable Long orderId,
            @Valid @RequestBody CreateOrderItemRequest request) {
        OrderItem orderItem = orderItemService.createOrderItem(
                orderId,
                request.coupaProductId(),
                request.requestedQuantity(),
                request.orderedAt()
        );
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(OrderItemAssembler.toResource(orderItem));
    }
}

