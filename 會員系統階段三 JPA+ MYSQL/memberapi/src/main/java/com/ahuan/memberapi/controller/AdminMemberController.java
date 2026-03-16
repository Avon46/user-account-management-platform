package com.ahuan.memberapi.controller;

import com.ahuan.memberapi.dto.MemberResponse;
import com.ahuan.memberapi.dto.MessageResponse;
import com.ahuan.memberapi.model.Member;
import com.ahuan.memberapi.service.MemberService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/admin/members")
public class AdminMemberController {

    private static final Logger log = LoggerFactory.getLogger(AdminMemberController.class);

    private final MemberService memberService;

    public AdminMemberController(MemberService memberService) {
        this.memberService = memberService;
    }

    @GetMapping
    public List<MemberResponse> findAll(Authentication authentication) {
        String adminEmail = authentication.getName();
        log.info("收到管理員查詢全部會員請求，adminEmail={}", adminEmail);

        return memberService.findAllMembers()
                .stream()
                .map(MemberResponse::new)
                .toList();
    }

    @GetMapping("/detail")
    public MemberResponse findMemberByEmail(@RequestParam String email, Authentication authentication) {
        String adminEmail = authentication.getName();
        log.info("收到管理員查詢單一會員請求，adminEmail={}, targetEmail={}", adminEmail, email);

        Member member = memberService.findByEmail(email);
        return new MemberResponse(member);
    }

    @PatchMapping("/deactivate")
    public MessageResponse deactivateMember(@RequestParam String email, Authentication authentication) {
        String adminEmail = authentication.getName();
        log.info("收到管理員停用會員請求，adminEmail={}, targetEmail={}", adminEmail, email);

        memberService.deactivateByAdmin(adminEmail, email);

        return new MessageResponse("會員停用成功");
    }
}
