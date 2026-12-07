package com.aiplatform.core.domain;

import java.util.List;

public sealed interface ValidationResult
        permits ValidationResult.Ready, ValidationResult.NotReady, ValidationResult.Failed {
    record Ready(String sku, CountryCode country) implements ValidationResult {
    }

    record NotReady(String sku, CountryCode country, List<String> reasons) implements ValidationResult {
        public NotReady {
            reasons = List.copyOf(reasons);
            if (reasons.isEmpty()) {
                throw new IllegalArgumentException("At least one rejection reason is required");
            }
        }
    }

    record Failed(String sku, CountryCode country, String errorCode, String message) implements ValidationResult {
    }

}
