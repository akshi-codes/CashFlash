package com.cashflash.dto.response;

import com.cashflash.enums.UserRole;

public record LogInResponse(
        String token,
        String fullName,
        String email,
        String phoneNumber,
        UserRole role,
        String profileImageUrl,
        Boolean isKycCompleted,
        Boolean isPinSet
) {}
