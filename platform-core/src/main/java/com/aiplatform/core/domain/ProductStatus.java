package com.aiplatform.core.domain;

import java.util.Locale;
import java.util.Objects;

public record ProductStatus(String sku, CountryCode country, ReadinessStatus status) {

    public ProductStatus {
        Objects.requireNonNull(sku, "SKU is required");
        Objects.requireNonNull(country, "Country is required");
        Objects.requireNonNull(status, "Status is required");
        sku = sku.strip().toUpperCase(Locale.ROOT);

        if (sku.isBlank()) {
            throw new IllegalArgumentException("SKU cannot be blank");
        }
    }

}