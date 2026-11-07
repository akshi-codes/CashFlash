package com.cashflash.dto.internal;

import com.cashflash.enums.MethodType;
import jakarta.validation.constraints.NotNull;

public record ActivatePaymentMethodRequest(
        @NotNull MethodType type,
        @NotNull Long methodId
) { }
