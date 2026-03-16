package com.ahuan.memberapi.model;

import jakarta.persistence.*;

@Entity
@Table(name = "members")
public class Member {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String password;

    @Column(nullable = false)
    private String phone;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private MemberStatus status;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private MemberRole role;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private MemberVip vipStatus;

    protected Member() {
    }

    public Member(String name, String email, String password, String phone,
                  MemberStatus status, MemberRole role, MemberVip vipStatus) {
        this.name = name;
        this.email = email;
        this.password = password;
        this.phone = phone;
        this.status = status;
        this.role = role;
        this.vipStatus = vipStatus;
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

    public String getPassword() {
        return password;
    }

    public String getMaskedPassword() {
        return maskPassword(password);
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

    private static String maskPassword(String password) {
        if (password == null) {
            return "";
        }

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < password.length(); i++) {
            sb.append('*');
        }
        return sb.toString();
    }

    public void updateProfile(String name, String phone) {
        if (name != null && !name.strip().isEmpty()) {
            this.name = name;
        }
        if (phone != null && !phone.strip().isEmpty()) {
            this.phone = phone;
        }
    }

    public void changePassword(String newPassword) {
        this.password = newPassword;
    }

    public void deactivate() {
        this.status = MemberStatus.INACTIVE;
    }

    public boolean isActive() {
        return this.status == MemberStatus.ACTIVE;
    }

    public void setVipStatus(MemberVip vipStatus) {
        this.vipStatus = vipStatus;
    }

    @Override
    public String toString() {
        return "Member{id=" + id +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", password='" + getMaskedPassword() + '\'' +
                ", phone='" + phone + '\'' +
                ", status=" + status +
                ", vipStatus=" + vipStatus +
                ", role=" + role +
                '}';
    }
}