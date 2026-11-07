package com.cashflash.dto.request;

import jakarta.validation.constraints.NotNull;

public record RemoveTrustedRequest(
        @NotNull Long contactId
) {}
