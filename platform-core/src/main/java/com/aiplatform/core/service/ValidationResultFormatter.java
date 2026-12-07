package com.aiplatform.core.service;

import com.aiplatform.core.domain.ValidationResult;

public final class ValidationResultFormatter {
    private ValidationResultFormatter() {
    }

    public static String format(ValidationResult result) {

        return switch (result) {

            case ValidationResult.Ready(var sku, var country) -> "%s is ready for sale in %s."
                    .formatted(sku, country);

            case ValidationResult.NotReady(var sku, var country, var reasons) -> "%s cannot be sold in %s. Reasons: %s"
                    .formatted(
                            sku,
                            country,
                            String.join(", ", reasons));

            case ValidationResult.Failed(var sku, var country, var errorCode, var message) ->
                "Validation failed for %s in %s [%s]: %s"
                        .formatted(
                                sku,
                                country,
                                errorCode,
                                message);
        };
    }
}
