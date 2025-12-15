package com.evaluacion.platform.u202019498.bd1.domain.model.valueobjects;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.Getter;

import java.util.UUID;

@Embeddable
@Getter
public class CoupaProductId {
    @Column(name = "coupa_product_id", nullable = false, length = 36, unique = false)
    private String value;

    protected CoupaProductId() {
    }

    private CoupaProductId(String value) {
        this.value = value;
    }

    public static CoupaProductId of(String value) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("Coupa product ID cannot be null or empty");
        }
        try {
            UUID.fromString(value);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Coupa product ID must be a valid UUID version 4", e);
        }
        return new CoupaProductId(value);
    }
}

