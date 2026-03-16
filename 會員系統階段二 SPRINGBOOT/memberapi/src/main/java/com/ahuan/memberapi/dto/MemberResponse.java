package com.ahuan.memberapi.dto;

import com.ahuan.memberapi.model.Member;
import com.ahuan.memberapi.model.MemberRole;
import com.ahuan.memberapi.model.MemberStatus;
import com.ahuan.memberapi.model.MemberVip;

public class MemberResponse {

    private Long id;
    private String name;
    private String email;
    private String phone;
    private MemberStatus status;
    private MemberRole role;
    private MemberVip vipStatus;

    public MemberResponse(Member member) {
        this.id = member.getId();
        this.name = member.getName();
        this.email = member.getEmail();
        this.phone = member.getPhone();
        this.status = member.getStatus();
        this.role = member.getRole();
        this.vipStatus = member.getVipStatus();
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public MemberStatus getStatus() {
        return status;
    }

    public MemberRole getRole() {
        return role;
    }

    public MemberVip getVipStatus() {
        return vipStatus;
    }
}