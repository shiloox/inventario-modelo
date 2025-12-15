package com.evaluacion.platform.u202019498.bd1.domain.model.aggregates;

import com.evaluacion.platform.u202019498.bd1.domain.model.enums.InventoryItemStatus;
import com.evaluacion.platform.u202019498.bd1.domain.model.valueobjects.CoupaProductId;
import com.evaluacion.platform.u202019498.bd1.domain.model.events.MinimumQuantityThresholdReachedEvent;
import com.evaluacion.platform.u202019498.shared.domain.model.aggregates.AuditableAbstractAggregateRoot;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;

// Representa un item de inventario con su cantidad disponible, reservada y pendiente
@Entity
@Table(name = "inventory_items", uniqueConstraints = {
    @UniqueConstraint(columnNames = "coupa_product_id")
})
@Getter
public class InventoryItem extends AuditableAbstractAggregateRoot<InventoryItem> {
    @Embedded
    @AttributeOverride(name = "value", column = @Column(name = "coupa_product_id", nullable = false, unique = true))
    private CoupaProductId coupaProductId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private InventoryItemStatus status;

    @NotNull
    @Column(nullable = false)
    private Double minimumQuantity;

    @NotNull
    @Column(nullable = false)
    private Double availableQuantity;

    @Column
    private Double reservedQuantity;

    @Column
    private Double pendingSupplyQuantity;

    protected InventoryItem() {
    }

    // Crea un nuevo item de inventario con las validaciones necesarias
    public InventoryItem(CoupaProductId coupaProductId, Double minimumQuantity, Double availableQuantity) {
        // La cantidad mínima debe ser mayor a 5
        if (minimumQuantity == null || minimumQuantity <= 5) {
            throw new IllegalArgumentException("Minimum quantity must be greater than 5");
        }
        // La cantidad disponible debe ser al menos el doble de la mínima
        if (availableQuantity == null || availableQuantity < (2 * minimumQuantity)) {
            throw new IllegalArgumentException("Available quantity must be at least double the minimum quantity");
        }
        
        this.coupaProductId = coupaProductId;
        this.minimumQuantity = minimumQuantity;
        this.availableQuantity = availableQuantity;
        this.status = InventoryItemStatus.WITH_STOCK; // Estado inicial: con stock
        this.reservedQuantity = 0.0; // Inicialmente no hay nada reservado
        this.pendingSupplyQuantity = 0.0; // Inicialmente no hay pedidos pendientes
    }

    // Reserva una cantidad completa cuando hay suficiente stock disponible
    public void reserveQuantity(Double quantity) {
        if (quantity == null || quantity <= 0) {
            throw new IllegalArgumentException("Reserved quantity must be greater than zero");
        }
        if (this.availableQuantity < quantity) {
            throw new IllegalArgumentException("Insufficient available quantity");
        }
        // Quita de disponible y suma a reservado
        this.availableQuantity -= quantity;
        this.reservedQuantity = (this.reservedQuantity == null ? 0.0 : this.reservedQuantity) + quantity;
        // Verifica si bajó del mínimo y genera evento si es necesario
        checkAndEmitThresholdEvent();
    }

    // Reserva lo que hay disponible cuando no hay suficiente stock para la orden completa
    public void reservePartialQuantity(Double availableQty, Double requestedQty) {
        if (availableQty == null || availableQty < 0) {
            throw new IllegalArgumentException("Available quantity must be non-negative");
        }
        if (requestedQty == null || requestedQty <= 0) {
            throw new IllegalArgumentException("Requested quantity must be greater than zero");
        }
        if (availableQty > this.availableQuantity) {
            availableQty = this.availableQuantity; // No puede reservar más de lo que hay
        }
        
        // Reserva todo lo disponible
        this.availableQuantity -= availableQty;
        this.reservedQuantity = (this.reservedQuantity == null ? 0.0 : this.reservedQuantity) + availableQty;
        
        // Calcula cuánto falta y lo suma a pedidos pendientes
        Double shortage = requestedQty - availableQty;
        if (shortage > 0) {
            this.pendingSupplyQuantity = (this.pendingSupplyQuantity == null ? 0.0 : this.pendingSupplyQuantity) + shortage;
        }
        
        // Verifica si bajó del mínimo y genera evento si es necesario
        checkAndEmitThresholdEvent();
    }

    // Verifica si la cantidad disponible bajó del mínimo y genera un evento
    private void checkAndEmitThresholdEvent() {
        if (this.availableQuantity < this.minimumQuantity && this.status != InventoryItemStatus.BELLOW_THRESHOLD) {
            // Calcula cuánto se necesita pedir: mínimo + pendientes
            Double requestedSupplyQuantity = this.minimumQuantity + (this.pendingSupplyQuantity == null ? 0.0 : this.pendingSupplyQuantity);
            this.addDomainEvent(new MinimumQuantityThresholdReachedEvent(
                this.coupaProductId,
                requestedSupplyQuantity
            ));
        }
    }

    // Cambia el estado a "por debajo del umbral" cuando se procesa el evento
    public void markAsBelowThreshold() {
        this.status = InventoryItemStatus.BELLOW_THRESHOLD;
    }
}

