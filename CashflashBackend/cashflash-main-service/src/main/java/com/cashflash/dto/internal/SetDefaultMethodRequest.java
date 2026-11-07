package com.cashflash.dto.internal;

import com.cashflash.enums.MethodType;
import jakarta.validation.constraints.NotNull;

public record SetDefaultMethodRequest(
        @NotNull MethodType type,
        @NotNull Long methodId
) { }
