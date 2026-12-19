package com.app.serviceImpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.app.dto.request.ForgotPasswordRequest;
import com.app.dto.request.ResetPasswordRequest;
import com.app.service.ForgotPasswordService;
import com.app.service.OTPService;

@Service
public class ForgotPasswordServiceImpl implements ForgotPasswordService {

    @Autowired
    private OTPService otpService;

    @Override
    public String sendOTP(ForgotPasswordRequest request) {

        otpService.sendOtp(request.getEmail());

        return "OTP sent successfully to your email.";
    }

    @Override
    public String resetPassword(ResetPasswordRequest request) {

        otpService.verifyOtp(
                request.getEmail(),
                request.getOtp());

        otpService.resetPassword(
                request.getEmail(),
                request.getNewPassword());

        return "Password reset successfully.";
    }
}