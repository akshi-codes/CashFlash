package com.cashflash.dto.request;

import jakarta.validation.constraints.NotNull;

public record DeactivateUserRequest(
        @NotNull Long userId
) {}
