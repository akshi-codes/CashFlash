package com.cashflash.dto.response;

import com.cashflash.enums.IdentifierType;

public record AddContactResponse (
        Long contactId,
        Long userId,
        String alias,
        IdentifierType identifierType,
        String identifierValue,
        Boolean isTrusted
){}
