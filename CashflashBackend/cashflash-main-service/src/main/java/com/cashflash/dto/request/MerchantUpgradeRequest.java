package com.cashflash.dto.request;

import com.cashflash.constants.ErrorMessages;
import com.cashflash.constants.Patterns;
import com.cashflash.enums.MerchantCategory;
import com.cashflash.exception.InvalidFieldException;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record MerchantUpgradeRequest(
        @NotBlank String businessName,
        @NotNull MerchantCategory category,
        @NotBlank String gstin
) {
    public MerchantUpgradeRequest {

        gstin = gstin == null ? null : gstin.trim().toUpperCase();

        if (gstin == null || !Patterns.GSTIN_PATTERN.matcher(gstin).matches()) {
            throw new InvalidFieldException(ErrorMessages.INVALID_GSTIN);
        }
    }
}
