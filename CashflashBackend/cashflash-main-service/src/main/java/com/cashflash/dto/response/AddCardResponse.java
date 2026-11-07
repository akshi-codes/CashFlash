package com.cashflash.dto.response;

import com.cashflash.enums.CardType;
import com.cashflash.enums.Provider;

public record AddCardResponse(
        String last4,
        Provider provider,
        CardType type,
        String expiryMonth,
        String expiryYear,
        String token
) {}
