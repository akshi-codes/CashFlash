package com.cashflash.dto.request;

import jakarta.validation.constraints.NotNull;

public record WalletDetailsRequest(
        @NotNull Long userId
) {}
