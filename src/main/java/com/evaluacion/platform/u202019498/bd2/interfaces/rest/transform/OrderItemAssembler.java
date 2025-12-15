package com.evaluacion.platform.u202019498.bd2.interfaces.rest.transform;

import com.evaluacion.platform.u202019498.bd2.domain.model.aggregates.OrderItem;
import com.evaluacion.platform.u202019498.bd2.interfaces.rest.resources.OrderItemResource;

public class OrderItemAssembler {
    public static OrderItemResource toResource(OrderItem orderItem) {
        return OrderItemResource.fromDomain(orderItem);
    }
}

