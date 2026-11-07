package com.cashflash.service;

import com.cashflash.dto.request.BalanceOperationRequest;
import com.cashflash.dto.request.BankAccountOperationRequest;
import com.cashflash.dto.request.VerifyBankAccountRequest;
import com.cashflash.dto.response.BalanceOperationResponse;
import com.cashflash.dto.response.BankAccountOperationResponse;
import com.cashflash.dto.response.VerifyBankAccountResponse;

// Defines PSP bank-account verification and balance operations.
public interface BankAccountPspService {
    VerifyBankAccountResponse verifyBankAccount(VerifyBankAccountRequest request);
    BankAccountOperationResponse debitFromBankAccount(String idempotencyKey, BankAccountOperationRequest request);
    BankAccountOperationResponse creditToBankAccount(String idempotencyKey, BankAccountOperationRequest request);
    BalanceOperationResponse getBalance(BalanceOperationRequest request);
}
