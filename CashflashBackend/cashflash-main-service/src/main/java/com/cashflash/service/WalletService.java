package com.cashflash.service;

import com.cashflash.dto.response.WalletDetailsResponse;

// Defines wallet detail retrieval operations.
public interface WalletService {
    WalletDetailsResponse getWalletDetails(Long userId);
}
