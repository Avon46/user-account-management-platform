package com.ahuan.memberapi.dto;

import jakarta.validation.constraints.NotBlank;

public class UpdateMyProfileRequest {

    @NotBlank(message = "姓名不可空白")
    private String name;

    @NotBlank(message = "電話不可空白")
    private String phone;

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }
}
