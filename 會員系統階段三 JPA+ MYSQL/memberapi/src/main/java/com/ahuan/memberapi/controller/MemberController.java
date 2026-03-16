package com.ahuan.memberapi.controller;

import com.ahuan.memberapi.dto.ChangeMyPasswordRequest;
import com.ahuan.memberapi.dto.LoginRequest;
import com.ahuan.memberapi.dto.LoginResponse;
import com.ahuan.memberapi.dto.MemberResponse;
import com.ahuan.memberapi.dto.MessageResponse;
import com.ahuan.memberapi.dto.RegisterRequest;
import com.ahuan.memberapi.dto.UpdateMyProfileRequest;
import com.ahuan.memberapi.model.Member;
import com.ahuan.memberapi.security.JwtService;
import com.ahuan.memberapi.service.MemberService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/members")
public class MemberController {

    private static final Logger log = LoggerFactory.getLogger(MemberController.class);

    private final MemberService memberService;
    private final JwtService jwtService;

    public MemberController(MemberService memberService, JwtService jwtService) {
        this.memberService = memberService;
        this.jwtService = jwtService;
    }

    @PostMapping("/register")
    public MemberResponse register(@Valid @RequestBody RegisterRequest request) {
        log.info("收到註冊請求，email={}", request.getEmail());

        Member member = memberService.register(
                request.getName(),
                request.getEmail(),
                request.getPassword(),
                request.getPhone(),
                request.getVipStatus()
        );

        return new MemberResponse(member);
    }

    @PostMapping("/login")
    public LoginResponse login(@Valid @RequestBody LoginRequest request) {
        log.info("收到登入請求，email={}", request.getEmail());

        Member member = memberService.login(
                request.getEmail(),
                request.getPassword()
        );

        String token = jwtService.generateToken(member);

        return new LoginResponse(
                token,
                jwtService.getExpirationMs(),
                new MemberResponse(member)
        );
    }

    @GetMapping("/me")
    public MemberResponse me(Authentication authentication) {
        String currentEmail = authentication.getName();
        log.info("收到查詢自己的會員資料請求，email={}", currentEmail);

        Member member = memberService.findByEmail(currentEmail);
        return new MemberResponse(member);
    }

    @PutMapping("/me/profile")
    public MemberResponse updateMyProfile(@Valid @RequestBody UpdateMyProfileRequest request,
                                          Authentication authentication) {
        String currentEmail = authentication.getName();
        log.info("收到更新自己的會員資料請求，email={}", currentEmail);

        Member member = memberService.updateProfile(
                currentEmail,
                request.getName(),
                request.getPhone()
        );

        return new MemberResponse(member);
    }

    @PatchMapping("/me/password")
    public MessageResponse changeMyPassword(@Valid @RequestBody ChangeMyPasswordRequest request,
                                            Authentication authentication) {
        String currentEmail = authentication.getName();
        log.info("收到修改自己的密碼請求，email={}", currentEmail);

        memberService.changePassword(
                currentEmail,
                request.getOldPassword(),
                request.getNewPassword()
        );

        return new MessageResponse("密碼修改成功");
    }

    @PatchMapping("/me/deactivate")
    public MessageResponse deactivateMe(Authentication authentication) {
        String currentEmail = authentication.getName();
        log.info("收到停用自己的帳號請求，email={}", currentEmail);

        memberService.deactivate(currentEmail);

        return new MessageResponse("帳號停用成功");
    }
}