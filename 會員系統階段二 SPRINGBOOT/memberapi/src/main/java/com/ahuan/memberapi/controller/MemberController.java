package com.ahuan.memberapi.controller;

import com.ahuan.memberapi.dto.LoginRequest;
import com.ahuan.memberapi.dto.MemberResponse;
import com.ahuan.memberapi.dto.RegisterRequest;
import com.ahuan.memberapi.model.Member;
import com.ahuan.memberapi.service.MemberService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;
import com.ahuan.memberapi.dto.UpdateProfileRequest;
import com.ahuan.memberapi.dto.ChangePasswordRequest;
import com.ahuan.memberapi.dto.MessageResponse;
import com.ahuan.memberapi.dto.DeactivateRequest;

@RestController
@RequestMapping("/api/members")
public class MemberController {

    private static final Logger log = LoggerFactory.getLogger(MemberController.class);

    private final MemberService memberService;

    public MemberController(MemberService memberService) {
        this.memberService = memberService;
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
    public MemberResponse login(@Valid @RequestBody LoginRequest request) {
        log.info("收到登入請求，email={}", request.getEmail());

        Member member = memberService.login(
                request.getEmail(),
                request.getPassword()
        );

        return new MemberResponse(member);
    }
    @GetMapping
    public MemberResponse findByEmail(@RequestParam String email) {
        log.info("收到查詢會員請求，email={}", email);

        Member member = memberService.findByEmail(email);

        return new MemberResponse(member);
    }
    @PutMapping("/profile")
    public MemberResponse updateProfile(@Valid @RequestBody UpdateProfileRequest request) {
        log.info("收到更新會員資料請求，email={}", request.getEmail());

        Member member = memberService.updateProfile(
                request.getEmail(),
                request.getName(),
                request.getPhone()
        );

        return new MemberResponse(member);
    }
    @PatchMapping("/password")
    public MessageResponse changePassword(@Valid @RequestBody ChangePasswordRequest request) {
        log.info("收到修改密碼請求，email={}", request.getEmail());

        memberService.changePassword(
                request.getEmail(),
                request.getOldPassword(),
                request.getNewPassword()
        );

        return new MessageResponse("密碼修改成功");
    }
    @PatchMapping("/deactivate")
    public MessageResponse deactivate(@Valid @RequestBody DeactivateRequest request) {
        log.info("收到停用帳號請求，email={}", request.getEmail());

        memberService.deactivate(request.getEmail());

        return new MessageResponse("帳號停用成功");
    }
}