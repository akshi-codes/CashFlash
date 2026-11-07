package com.cashflash.dto.internal;

import com.cashflash.enums.CardType;
import com.cashflash.enums.Provider;

public record CardResponse (
    Long cardId,
    String last4,
    Provider provider,
    CardType type,
    String expiryMonth,
    String expiryYear,
    Boolean isDefault,
    Boolean isActive
) {}
