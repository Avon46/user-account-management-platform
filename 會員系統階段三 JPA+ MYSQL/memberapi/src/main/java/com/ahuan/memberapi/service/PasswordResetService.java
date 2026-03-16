package com.ahuan.memberapi.service;

import com.ahuan.memberapi.dto.ForgotPasswordResponse;
import com.ahuan.memberapi.model.Member;
import com.ahuan.memberapi.model.PasswordResetToken;
import com.ahuan.memberapi.repository.MemberRepository;
import com.ahuan.memberapi.repository.PasswordResetTokenRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class PasswordResetService {

    private static final Logger log = LoggerFactory.getLogger(PasswordResetService.class);

    private final MemberRepository memberRepository;
    private final PasswordResetTokenRepository passwordResetTokenRepository;
    private final PasswordEncoder passwordEncoder;
    private final MailService mailService;

    public PasswordResetService(MemberRepository memberRepository,
                                PasswordResetTokenRepository passwordResetTokenRepository,
                                PasswordEncoder passwordEncoder,
                                MailService mailService) {
        this.memberRepository = memberRepository;
        this.passwordResetTokenRepository = passwordResetTokenRepository;
        this.passwordEncoder = passwordEncoder;
        this.mailService = mailService;
    }

    @Transactional
    public ForgotPasswordResponse forgotPassword(String email) {
        String normalizedEmail = normalizeEmail(email);

        log.info("收到忘記密碼請求，email={}", normalizedEmail);

        Member member = memberRepository.findByEmail(normalizedEmail)
                .orElseThrow(() -> {
                    log.warn("忘記密碼失敗，會員不存在，email={}", normalizedEmail);
                    return new IllegalArgumentException("會員不存在");
                });

        if (!member.isActive()) {
            log.warn("忘記密碼失敗，會員已停用，email={}", normalizedEmail);
            throw new IllegalStateException("會員已停用");
        }

        passwordResetTokenRepository.deleteByEmail(normalizedEmail);

        String token = UUID.randomUUID().toString().replace("-", "");
        LocalDateTime expiresAt = LocalDateTime.now().plusMinutes(15);

        PasswordResetToken resetToken = new PasswordResetToken(
                normalizedEmail,
                token,
                expiresAt
        );

        passwordResetTokenRepository.save(resetToken);

        String resetUrl = "http://localhost:5500/reset-password.html?token=" + token;

        mailService.sendPasswordResetMail(normalizedEmail, resetUrl);

        return new ForgotPasswordResponse(
                "已寄出重設密碼信件",
                null,
                null,
                expiresAt
        );
    }

    @Transactional
    public void resetPassword(String token, String newPassword) {
        log.info("開始重設密碼，token={}", token);

        PasswordResetToken resetToken = passwordResetTokenRepository.findByToken(token)
                .orElseThrow(() -> {
                    log.warn("重設密碼失敗，token 不存在");
                    return new IllegalArgumentException("重設密碼連結無效");
                });

        if (resetToken.isUsed()) {
            log.warn("重設密碼失敗，token 已使用，token={}", token);
            throw new IllegalStateException("重設密碼連結已使用");
        }

        if (resetToken.isExpired()) {
            log.warn("重設密碼失敗，token 已過期，token={}", token);
            throw new IllegalStateException("重設密碼連結已過期");
        }

        Member member = memberRepository.findByEmail(resetToken.getEmail())
                .orElseThrow(() -> {
                    log.warn("重設密碼失敗，會員不存在，email={}", resetToken.getEmail());
                    return new IllegalArgumentException("會員不存在");
                });

        if (!member.isActive()) {
            log.warn("重設密碼失敗，會員已停用，email={}", member.getEmail());
            throw new IllegalStateException("會員已停用");
        }

        member.changePassword(passwordEncoder.encode(newPassword));
        memberRepository.save(member);

        resetToken.markUsed();
        passwordResetTokenRepository.save(resetToken);

        log.info("重設密碼成功，email={}", member.getEmail());
    }

    private String normalizeEmail(String email) {
        if (email == null) {
            return "";
        }
        return email.trim().toLowerCase();
    }
}