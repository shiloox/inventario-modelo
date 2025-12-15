package com.evaluacion.platform.u202019498.bd1.domain.model.events;

import com.evaluacion.platform.u202019498.bd1.domain.model.valueobjects.CoupaProductId;

public record MinimumQuantityThresholdReachedEvent(
    CoupaProductId coupaProductId,
    Double requestedSupplyQuantity
) {
}

