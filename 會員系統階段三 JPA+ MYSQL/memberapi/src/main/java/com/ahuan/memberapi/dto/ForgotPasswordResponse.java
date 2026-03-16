package com.ahuan.memberapi.dto;

import java.time.LocalDateTime;

public class ForgotPasswordResponse {

    private String message;
    private String resetToken;
    private String resetUrl;
    private LocalDateTime expiresAt;

    public ForgotPasswordResponse(String message, String resetToken, String resetUrl, LocalDateTime expiresAt) {
        this.message = message;
        this.resetToken = resetToken;
        this.resetUrl = resetUrl;
        this.expiresAt = expiresAt;
    }

    public String getMessage() {
        return message;
    }

    public String getResetToken() {
        return resetToken;
    }

    public String getResetUrl() {
        return resetUrl;
    }

    public LocalDateTime getExpiresAt() {
        return expiresAt;
    }
}