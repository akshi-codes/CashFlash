package com.cashflash.dto.response;

import com.cashflash.enums.KycStatus;

public record PendingKycUpgradeResponse(
        Long userId,
        String fullName,
        String email,
        KycStatus kycStatus
) {}
