package com.app.service;

import com.app.dto.request.ForgotPasswordRequest;
import com.app.dto.request.ResetPasswordRequest;

public interface ForgotPasswordService {

    String sendOTP(ForgotPasswordRequest request);

    String resetPassword(ResetPasswordRequest request);

}