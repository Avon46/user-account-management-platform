package com.ahuan.memberapi.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class ChangeMyPasswordRequest {

    @NotBlank(message = "舊密碼不可空白")
    private String oldPassword;

    @NotBlank(message = "新密碼不可空白")
    @Size(min = 8, message = "新密碼至少需要 8 碼")
    private String newPassword;

    public String getOldPassword() {
        return oldPassword;
    }

    public String getNewPassword() {
        return newPassword;
    }

    public void setOldPassword(String oldPassword) {
        this.oldPassword = oldPassword;
    }

    public void setNewPassword(String newPassword) {
        this.newPassword = newPassword;
    }
}
