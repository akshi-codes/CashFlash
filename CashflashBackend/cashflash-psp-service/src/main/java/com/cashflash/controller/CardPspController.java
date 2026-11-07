package com.cashflash.controller;

import com.cashflash.constants.ApiPaths;
import com.cashflash.dto.request.CardOperationRequest;
import com.cashflash.dto.request.VerifyCardRequest;
import com.cashflash.dto.response.CardOperationResponse;
import com.cashflash.dto.response.VerifyCardResponse;
import com.cashflash.service.CardPspService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping(ApiPaths.CARD_PSP_BASE)
// Exposes PSP card verification and balance operations.
public class CardPspController {

    private final CardPspService cardPspService;

    @PostMapping(ApiPaths.CARD_PSP_VERIFY)
    public VerifyCardResponse verify(@RequestBody @Valid VerifyCardRequest request) {
        return cardPspService.verifyCard(request);
    }

    @PostMapping(ApiPaths.CARD_PSP_DEBIT)
    public CardOperationResponse debit(
            @RequestHeader("Idempotency-Key") String idempotencyKey,
            @RequestBody @Valid CardOperationRequest request
    ) {
        return cardPspService.debitFromCard(idempotencyKey, request);
    }

    @PostMapping(ApiPaths.CARD_PSP_CREDIT)
    public CardOperationResponse credit(
            @RequestHeader("Idempotency-Key") String idempotencyKey,
            @RequestBody @Valid CardOperationRequest request
    ) {
        return cardPspService.creditToCard(idempotencyKey, request);
    }
}
