package com.ahuan.memberapi.controller;

import com.ahuan.memberapi.dto.ForgotPasswordRequest;
import com.ahuan.memberapi.dto.ForgotPasswordResponse;
import com.ahuan.memberapi.dto.MessageResponse;
import com.ahuan.memberapi.dto.ResetPasswordRequest;
import com.ahuan.memberapi.service.PasswordResetService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/password")
public class PasswordResetController {

    private static final Logger log = LoggerFactory.getLogger(PasswordResetController.class);

    private final PasswordResetService passwordResetService;

    public PasswordResetController(PasswordResetService passwordResetService) {
        this.passwordResetService = passwordResetService;
    }

    @PostMapping("/forgot")
    public ForgotPasswordResponse forgotPassword(@Valid @RequestBody ForgotPasswordRequest request) {
        log.info("收到 forgot password API 請求，email={}", request.getEmail());
        return passwordResetService.forgotPassword(request.getEmail());
    }

    @PostMapping("/reset")
    public MessageResponse resetPassword(@Valid @RequestBody ResetPasswordRequest request) {
        log.info("收到 reset password API 請求");
        passwordResetService.resetPassword(request.getToken(), request.getNewPassword());
        return new MessageResponse("密碼重設成功");
    }
}
