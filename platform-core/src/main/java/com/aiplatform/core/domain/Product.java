package com.aiplatform.core.domain;

import java.math.BigDecimal;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;

public record Product(String sku, BigDecimal price, int stock, Set<CountryCode> countries) {
    
    public Product {
        Objects.requireNonNull(sku, "SKU is required");
        Objects.requireNonNull(price, "Price is required");
        Objects.requireNonNull(countries, "Countries are required");
        sku = sku.strip().toUpperCase(Locale.ROOT);

        if (sku.isBlank()) {
            throw new IllegalArgumentException("SKU cannot be blank");
        }
        if (price.signum() < 0) {
            throw new IllegalArgumentException("Price cannot be negative");
        }
        if (stock < 0) {
            throw new IllegalArgumentException("Stock cannot be negative");
        }
        if (countries.isEmpty()) {
            throw new IllegalArgumentException("At least one country is required");            
        }
        countries = Set.copyOf(countries);
    }

    public boolean isReadyFor(CountryCode country) {
        Objects.requireNonNull(country, "Country is required");
        return price.signum() > 0 && stock > 0 && countries.contains(country);
    }
}
