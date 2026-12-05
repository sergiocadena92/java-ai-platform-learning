package com.aiplatform.core.domain;

public record MarketStatus(CountryCode country, boolean enabled) {

    public MarketStatus {
        if (country == null) {
            throw new IllegalArgumentException("Country is required");
        }
    }

}
