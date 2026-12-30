package com.bookstore.service;

import com.bookstore.entity.OtpStore;
import com.bookstore.repository.OtpStoreRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.security.SecureRandom;
import java.util.Optional;

@Service
public class OtpService {

    @Autowired
    private EmailService emailService;

    @Autowired
    private OtpStoreRepository otpStoreRepository;

    private static final int MAX_ATTEMPTS = 5;
    private final SecureRandom random = new SecureRandom();

    public String generateAndSendOtp(String phone, String email) {
        String key = email != null && !email.isEmpty() ? email : phone;
        if (key == null || key.isBlank()) {
            throw new RuntimeException("Vui lòng nhập email!");
        }
        // Chờ 60 giây giữa 2 lần gửi, tránh spam và xin mã mới để dò tiếp
        otpStoreRepository.findTopByEmailAndUsedFalseOrderByExpiresAtDesc(key.trim()).ifPresent(last -> {
            if (last.getExpiresAt().isAfter(LocalDateTime.now().plusMinutes(4))) {
                throw new RuntimeException("Vui lòng đợi 60 giây trước khi gửi lại mã!");
            }
        });

        String otp = String.format("%06d", random.nextInt(1_000_000));

        System.out.println("OTP được tạo cho " + email + " (lưu vào DB, hạn 5 phút)");

        // Lưu OTP vào database với thời hạn 5 phút
        OtpStore store = OtpStore.builder()
                .email(key.trim())
                .otp(otp)
                .expiresAt(LocalDateTime.now().plusMinutes(5))
                .used(false)
                .build();
        otpStoreRepository.save(store);

        // Gửi OTP qua Email
        if (email != null && !email.isEmpty()) {
            try {
                emailService.sendOtpEmail(email, otp);
            } catch (Exception ex) {
                System.err.println("Không thể gửi email OTP: " + ex.getMessage());
            }
        }

        return otp;
    }

    public boolean verifyOtp(String key, String otp, boolean consume) {
        if (key == null || otp == null) return false;

        Optional<OtpStore> stored = otpStoreRepository
                .findTopByEmailAndUsedFalseOrderByExpiresAtDesc(key.trim());
        if (stored.isEmpty()) return false;

        OtpStore otpStore = stored.get();
        int attempts = otpStore.getAttempts() == null ? 0 : otpStore.getAttempts();
        if (LocalDateTime.now().isAfter(otpStore.getExpiresAt()) || attempts >= MAX_ATTEMPTS) {
            return false;
        }

        if (!otpStore.getOtp().equals(otp.trim())) {
            otpStore.setAttempts(attempts + 1);
            otpStoreRepository.save(otpStore);
            return false;
        }

        if (consume) {
            otpStore.setUsed(true);
            otpStoreRepository.save(otpStore);
        }
        return true;
    }
}
