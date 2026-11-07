package com.cashflash.dto.request;

import com.cashflash.enums.KycStatus;
import jakarta.validation.constraints.NotNull;

public record AdminReviewKycUpgradeRequest(
        @NotNull Long userId,
        @NotNull KycStatus kycStatus
) {}
