package com.ahuan.memberapi.dto;

import com.ahuan.memberapi.model.MemberVip;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class RegisterRequest {

    @NotBlank(message = "姓名不可空白")
    private String name;

    @NotBlank(message = "Email 不可空白")
    @Email(message = "Email 格式錯誤")
    private String email;

    @NotBlank(message = "密碼不可空白")
    @Size(min = 8, message = "密碼至少需要 8 碼")
    private String password;

    @NotBlank(message = "電話不可空白")
    private String phone;

    private MemberVip vipStatus = MemberVip.NOTVIP;

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public String getPhone() {
        return phone;
    }

    public MemberVip getVipStatus() {
        return vipStatus;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setVipStatus(MemberVip vipStatus) {
        this.vipStatus = vipStatus;
    }
}