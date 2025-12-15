package com.evaluacion.platform.u202019498.bd1.domain.model.enums;

public enum InventoryItemStatus {
    WITH_STOCK(0),
    BELLOW_THRESHOLD(1),
    AUDITING(2),
    DISABLED(3);

    private final int id;

    InventoryItemStatus(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }
}

