package com.cashflash.dto.response;

import com.cashflash.dto.internal.BankAccountResponse;
import com.cashflash.dto.internal.CardResponse;
import com.cashflash.dto.internal.WalletResponse;

import java.util.List;

public record UserPaymentMethodsResponse(
        WalletResponse wallet,
        List<BankAccountResponse> bankAccounts,
        List<CardResponse> cards
) {}
