package com.cashflash.dto.response;

import com.cashflash.enums.MerchantCategory;

public record MerchantUpgradeResponse (Long merchantId, String businessName, MerchantCategory category, String gstin) {
}
