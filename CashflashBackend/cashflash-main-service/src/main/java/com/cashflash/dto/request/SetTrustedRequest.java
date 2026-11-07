package com.cashflash.dto.request;

import jakarta.validation.constraints.NotNull;

public record SetTrustedRequest(
        @NotNull Long contactId
) {}
