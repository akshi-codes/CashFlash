package com.cashflash.dto.response;

import com.cashflash.enums.KycStatus;

public record AdminReviewKycUpgradeResponse(
        Long userId,
        KycStatus kycStatus
) {}
