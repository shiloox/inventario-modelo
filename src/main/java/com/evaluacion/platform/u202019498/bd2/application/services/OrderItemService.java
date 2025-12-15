package com.evaluacion.platform.u202019498.bd2.application.services;

import com.evaluacion.platform.u202019498.bd1.application.acl.InventoryItemUpdateACL;
import com.evaluacion.platform.u202019498.bd1.domain.model.aggregates.InventoryItem;
import com.evaluacion.platform.u202019498.bd2.domain.model.aggregates.OrderItem;
import com.evaluacion.platform.u202019498.bd2.domain.model.enums.OrderItemStatus;
import com.evaluacion.platform.u202019498.bd2.domain.model.valueobjects.CoupaProductId;
import com.evaluacion.platform.u202019498.bd2.infrastructure.persistence.jpa.repositories.OrderItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

// Servicio que crea items de orden y actualiza el inventario correspondiente
@Service
@RequiredArgsConstructor
public class OrderItemService {
    private final OrderItemRepository orderItemRepository;
    private final InventoryItemUpdateACL inventoryItemUpdateACL;
    private final ApplicationEventPublisher eventPublisher;

    // Crea un nuevo item de orden y actualiza el inventario
    @Transactional
    public OrderItem createOrderItem(Long orderId, String coupaProductIdValue, Double requestedQuantity, LocalDateTime orderedAt) {
        // Convierte el texto a un objeto válido (verifica que sea un UUID correcto)
        CoupaProductId coupaProductId = CoupaProductId.of(coupaProductIdValue);
        
        // Verifica que no exista otro item de orden con el mismo ID de orden y producto
        if (orderItemRepository.findByOrderIdAndCoupaProductIdValue(orderId, coupaProductIdValue).isPresent()) {
            throw new IllegalArgumentException("An order item with the same order ID and coupa product ID already exists");
        }
        
        // Busca el item de inventario correspondiente (comunica con BD1)
        InventoryItem inventoryItem = inventoryItemUpdateACL.findInventoryItemByCoupaProductId(coupaProductIdValue)
                .orElseThrow(() -> new IllegalArgumentException("Inventory item with the specified coupa product ID does not exist"));
        
        // Crea el nuevo item de orden
        OrderItem orderItem = new OrderItem(orderId, coupaProductId, requestedQuantity, orderedAt);
        
        // Actualiza el inventario según cuánto hay disponible
        Double availableQuantity = inventoryItem.getAvailableQuantity();
        
        if (availableQuantity >= requestedQuantity) {
            // Hay suficiente: reserva todo y marca como listo para despachar
            inventoryItem.reserveQuantity(requestedQuantity);
            orderItem.setStatus(OrderItemStatus.READY_FOR_DISPATCH);
        } else {
            // No hay suficiente: reserva lo disponible y marca como esperando inventario
            inventoryItem.reservePartialQuantity(availableQuantity, requestedQuantity);
            orderItem.setStatus(OrderItemStatus.WAITING_FOR_INVENTORY);
        }
        
        // Guarda los cambios en el inventario (puede generar eventos si bajó del mínimo)
        inventoryItemUpdateACL.updateInventoryItem(inventoryItem);
        
        // Guarda el item de orden
        OrderItem saved = orderItemRepository.save(orderItem);
        
        // Envía los eventos que el item haya generado
        saved.domainEvents().forEach(eventPublisher::publishEvent);
        
        return saved;
    }
}

