package com.cashflash.service;

import com.cashflash.dto.request.CardOperationRequest;
import com.cashflash.dto.request.VerifyCardRequest;
import com.cashflash.dto.response.CardOperationResponse;
import com.cashflash.dto.response.VerifyCardResponse;

// Defines PSP card verification and balance operations.
public interface CardPspService {
    VerifyCardResponse verifyCard(VerifyCardRequest request);
    CardOperationResponse debitFromCard(String idempotencyKey, CardOperationRequest request);
    CardOperationResponse creditToCard(String idempotencyKey, CardOperationRequest request);
}
