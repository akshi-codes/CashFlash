package com.cashflash.service;

import com.cashflash.dto.request.*;
import com.cashflash.dto.response.*;

public interface AuthUserService {
    LogInResponse logIn(LogInRequest request); //To login

    GetOtpResponse getOtp(GetOtpRequest request); //To get OTP

    VerifyOtpResponse verifyOtp(VerifyOtpRequest request); //To verify OTP

    ResetPasswordResponse resetPassword(ResetPasswordRequest request); // To reset password

    SetPinResponse setPin(Long userId, SetPinRequest request);

    VerifyPinResponse verifyPin(Long userId, VerifyPinRequest request);
}
