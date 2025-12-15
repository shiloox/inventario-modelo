package com.evaluacion.platform.u202019498.bd2.domain.model.enums;

public enum OrderItemStatus {
    READY_FOR_DISPATCH(0),
    WAITING_FOR_INVENTORY(1),
    DISPATCHING(2),
    COMPLETED(3);

    private final int id;

    OrderItemStatus(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }
}

