package com.cashflash.dto.response;

import com.cashflash.enums.KycStatus;

public record GetKycUpgradeStatusResponse(
        KycStatus kycStatus
) {}
