package com.cashflash.service;

import com.cashflash.dto.request.MerchantUpgradeRequest;
import com.cashflash.dto.response.MerchantUpgradeResponse;

public interface MerchantService {
    MerchantUpgradeResponse upgradeToMerchant(Long userId, MerchantUpgradeRequest request); // to upgrade from user to merchant
}
