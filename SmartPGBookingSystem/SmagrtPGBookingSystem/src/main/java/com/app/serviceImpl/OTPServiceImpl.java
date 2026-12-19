package com.app.serviceImpl;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.app.entity.OTP;
import com.app.entity.User;
import com.app.repository.OTPRepository;
import com.app.repository.UserRepository;
import com.app.service.EmailService;
import com.app.service.OTPService;

@Service
public class OTPServiceImpl implements OTPService {

    @Autowired
    private OTPRepository otpRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private EmailService emailService;

    @Override
    public void sendOtp(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Delete old OTP if exists
        otpRepository.deleteByEmail(email);

        String otp = String.valueOf((int) ((Math.random() * 900000) + 100000));

        OTP otpEntity = new OTP();
        otpEntity.setEmail(email);
        otpEntity.setOtp(otp);
        otpEntity.setExpiryTime(LocalDateTime.now().plusMinutes(5));

        otpRepository.save(otpEntity);

        emailService.sendEmail(
                email,
                "Password Reset OTP",
                "Your OTP is : " + otp + "\n\nValid for 5 minutes."
        );
    }

    @Override
    public String verifyOtp(String email, String otp) {

        OTP savedOtp = otpRepository.findTopByEmailOrderByIdDesc(email)
                .orElseThrow(() -> new RuntimeException("OTP not found"));

        if (!savedOtp.getOtp().equals(otp)) {
            throw new RuntimeException("Invalid OTP");
        }

        if (savedOtp.getExpiryTime().isBefore(LocalDateTime.now())) {
            throw new RuntimeException("OTP Expired");
        }

        return "OTP verified successfully";
    }
    @Override
    public void resetPassword(String email, String password) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setPassword(passwordEncoder.encode(password));

        userRepository.save(user);

        otpRepository.deleteByEmail(email);
    }
}