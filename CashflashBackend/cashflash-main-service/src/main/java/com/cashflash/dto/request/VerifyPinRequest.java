package com.cashflash.dto.request;

import com.cashflash.constants.ErrorMessages;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record VerifyPinRequest(
        @NotBlank(message = ErrorMessages.INVALID_PIN)
        @Pattern(regexp = "^\\d{6}$", message = ErrorMessages.INVALID_PIN)
        String pin
) {}
