package com.cashflash.service;

import com.cashflash.dto.request.RespondToPaymentRequestRequest;
import com.cashflash.dto.request.SendPaymentRequestRequest;
import com.cashflash.dto.response.PaymentRequestResponse;
import com.cashflash.dto.response.PaymentRequestsResponse;

import java.util.List;

// Defines the payment-request workflow operations.
public interface PaymentRequestService {

    PaymentRequestResponse sendPaymentRequest(Long requesterId, SendPaymentRequestRequest request);

    PaymentRequestResponse respondToPaymentRequest(Long recipientId, Long requestId, RespondToPaymentRequestRequest request);

    PaymentRequestResponse cancelPaymentRequest(Long requesterId, Long requestId);

    int expireDueRequests();

    List<PaymentRequestsResponse>  getAllPaymentRequests(Long userId);
}
