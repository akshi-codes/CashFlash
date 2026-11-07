package com.cashflash.dto.request;

import com.cashflash.enums.ParticipantStatus;
import jakarta.validation.constraints.NotNull;

public record RespondToPaymentRequestRequest(
        @NotNull Long requestId,
        @NotNull ParticipantStatus status
) {
}
