package com.ahuan.memberapi.dto;

public class LoginResponse {

    private String tokenType;
    private String accessToken;
    private long expiresIn;
    private MemberResponse member;

    public LoginResponse(String accessToken, long expiresIn, MemberResponse member) {
        this.tokenType = "Bearer";
        this.accessToken = accessToken;
        this.expiresIn = expiresIn;
        this.member = member;
    }

    public String getTokenType() {
        return tokenType;
    }

    public String getAccessToken() {
        return accessToken;
    }

    public long getExpiresIn() {
        return expiresIn;
    }

    public MemberResponse getMember() {
        return member;
    }
}