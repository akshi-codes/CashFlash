package com.cashflash.dto.internal;

import com.cashflash.enums.MethodType;
import jakarta.validation.constraints.NotNull;

public record DeactivatePaymentMethodRequest(
        @NotNull MethodType type,
        @NotNull Long methodId
) { }
