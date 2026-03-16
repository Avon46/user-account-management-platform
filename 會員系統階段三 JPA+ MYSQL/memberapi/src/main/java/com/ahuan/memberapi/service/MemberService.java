package com.ahuan.memberapi.service;

import com.ahuan.memberapi.model.Member;
import com.ahuan.memberapi.model.MemberRole;
import com.ahuan.memberapi.model.MemberStatus;
import com.ahuan.memberapi.model.MemberVip;
import com.ahuan.memberapi.repository.MemberRepository;
import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.Comparator;
import java.util.List;

@Service
public class MemberService {

    private static final Logger log = LoggerFactory.getLogger(MemberService.class);

    private final MemberRepository memberRepository;
    private final PasswordEncoder passwordEncoder;

    public MemberService(MemberRepository memberRepository, PasswordEncoder passwordEncoder) {
        this.memberRepository = memberRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @PostConstruct
    public void initAdmin() {
        String adminEmail = normalizeEmail("admin@example.com");

        if (memberRepository.findByEmail(adminEmail).isPresent()) {
            log.info("預設管理員已存在，email={}", adminEmail);
            return;
        }

        Member admin = new Member(
                "系統管理員",
                adminEmail,
                passwordEncoder.encode("admin1234"),
                "0912345678",
                MemberStatus.ACTIVE,
                MemberRole.ADMIN,
                MemberVip.VIP
        );

        memberRepository.save(admin);
        log.info("預設管理員建立完成，email={}", admin.getEmail());
    }

    public Member register(String name, String email, String password, String phone, MemberVip vipStatus) {
        String normalizedName = normalizeText(name);
        String normalizedEmail = normalizeEmail(email);
        String normalizedPhone = normalizeText(phone);

        log.info("開始註冊會員，email={}", normalizedEmail);

        validateRegisterInput(normalizedName, normalizedEmail, password, normalizedPhone);

        if (memberRepository.findByEmail(normalizedEmail).isPresent()) {
            log.warn("註冊失敗，email 已存在，email={}", normalizedEmail);
            throw new IllegalArgumentException("此 Email 已被註冊");
        }

        Member member = new Member(
                normalizedName,
                normalizedEmail,
                passwordEncoder.encode(password),
                normalizedPhone,
                MemberStatus.ACTIVE,
                MemberRole.USER,
                vipStatus == null ? MemberVip.NOTVIP : vipStatus
        );

        memberRepository.save(member);
        log.info("註冊成功，memberId={}, email={}", member.getId(), member.getEmail());

        return member;
    }

    public Member login(String email, String password) {
        String normalizedEmail = normalizeEmail(email);

        log.info("開始登入流程，email={}", normalizedEmail);

        if (normalizedEmail.isBlank()) {
            log.warn("登入失敗，email 空白");
            throw new IllegalArgumentException("Email 不可空白");
        }

        if (password == null || password.isBlank()) {
            log.warn("登入失敗，password 空白，email={}", normalizedEmail);
            throw new IllegalArgumentException("密碼不可空白");
        }

        Member member = memberRepository.findByEmail(normalizedEmail)
                .orElseThrow(() -> {
                    log.warn("登入失敗，會員不存在，email={}", normalizedEmail);
                    return new IllegalArgumentException("會員不存在");
                });

        if (!member.isActive()) {
            log.warn("登入失敗，會員已停用，email={}", normalizedEmail);
            throw new IllegalStateException("會員已停用");
        }

        if (!passwordEncoder.matches(password, member.getPassword())) {
            log.warn("登入失敗，密碼錯誤，email={}", normalizedEmail);
            throw new IllegalArgumentException("密碼錯誤");
        }

        log.info("登入成功，memberId={}, email={}", member.getId(), member.getEmail());
        return member;
    }

    public Member findByEmail(String email) {
        String normalizedEmail = normalizeEmail(email);

        log.info("開始查詢會員，email={}", normalizedEmail);

        if (normalizedEmail.isBlank()) {
            log.warn("查詢會員失敗，email 空白");
            throw new IllegalArgumentException("Email 不可空白");
        }

        Member member = memberRepository.findByEmail(normalizedEmail)
                .orElseThrow(() -> {
                    log.warn("查詢會員失敗，會員不存在，email={}", normalizedEmail);
                    return new IllegalArgumentException("會員不存在");
                });

        log.info("查詢會員成功，memberId={}, email={}", member.getId(), member.getEmail());
        return member;
    }

    public Member updateProfile(String email, String name, String phone) {
        String normalizedEmail = normalizeEmail(email);
        String normalizedName = normalizeText(name);
        String normalizedPhone = normalizeText(phone);

        log.info("開始更新會員資料，email={}", normalizedEmail);

        if (normalizedEmail.isBlank()) {
            log.warn("更新會員失敗，email 空白");
            throw new IllegalArgumentException("Email 不可空白");
        }

        if (normalizedName.isBlank()) {
            log.warn("更新會員失敗，name 空白，email={}", normalizedEmail);
            throw new IllegalArgumentException("姓名不可空白");
        }

        if (normalizedPhone.isBlank()) {
            log.warn("更新會員失敗，phone 空白，email={}", normalizedEmail);
            throw new IllegalArgumentException("電話不可空白");
        }

        Member member = memberRepository.findByEmail(normalizedEmail)
                .orElseThrow(() -> {
                    log.warn("更新會員失敗，會員不存在，email={}", normalizedEmail);
                    return new IllegalArgumentException("會員不存在");
                });

        member.updateProfile(normalizedName, normalizedPhone);
        memberRepository.save(member);

        log.info("更新會員成功，memberId={}, email={}", member.getId(), member.getEmail());
        return member;
    }

    public void changePassword(String email, String oldPassword, String newPassword) {
        String normalizedEmail = normalizeEmail(email);

        log.info("開始修改密碼，email={}", normalizedEmail);

        if (normalizedEmail.isBlank()) {
            log.warn("修改密碼失敗，email 空白");
            throw new IllegalArgumentException("Email 不可空白");
        }

        if (oldPassword == null || oldPassword.isBlank()) {
            log.warn("修改密碼失敗，舊密碼空白，email={}", normalizedEmail);
            throw new IllegalArgumentException("舊密碼不可空白");
        }

        if (newPassword == null || newPassword.isBlank()) {
            log.warn("修改密碼失敗，新密碼空白，email={}", normalizedEmail);
            throw new IllegalArgumentException("新密碼不可空白");
        }

        if (newPassword.length() < 8) {
            log.warn("修改密碼失敗，新密碼長度不足，email={}", normalizedEmail);
            throw new IllegalArgumentException("新密碼至少需要 8 碼");
        }

        Member member = memberRepository.findByEmail(normalizedEmail)
                .orElseThrow(() -> {
                    log.warn("修改密碼失敗，會員不存在，email={}", normalizedEmail);
                    return new IllegalArgumentException("會員不存在");
                });

        if (!member.isActive()) {
            log.warn("修改密碼失敗，會員已停用，email={}", normalizedEmail);
            throw new IllegalStateException("會員已停用");
        }

        if (!passwordEncoder.matches(oldPassword, member.getPassword())) {
            log.warn("修改密碼失敗，舊密碼錯誤，email={}", normalizedEmail);
            throw new IllegalArgumentException("舊密碼錯誤");
        }

        if (oldPassword.equals(newPassword)) {
            log.warn("修改密碼失敗，新舊密碼相同，email={}", normalizedEmail);
            throw new IllegalArgumentException("新密碼不可與舊密碼相同");
        }

        member.changePassword(passwordEncoder.encode(newPassword));
        memberRepository.save(member);

        log.info("修改密碼成功，memberId={}, email={}", member.getId(), member.getEmail());
    }

    public void deactivate(String email) {
        String normalizedEmail = normalizeEmail(email);

        log.info("開始停用帳號，email={}", normalizedEmail);

        if (normalizedEmail.isBlank()) {
            log.warn("停用帳號失敗，email 空白");
            throw new IllegalArgumentException("Email 不可空白");
        }

        Member member = memberRepository.findByEmail(normalizedEmail)
                .orElseThrow(() -> {
                    log.warn("停用帳號失敗，會員不存在，email={}", normalizedEmail);
                    return new IllegalArgumentException("會員不存在");
                });

        if (!member.isActive()) {
            log.warn("停用帳號失敗，會員已停用，email={}", normalizedEmail);
            throw new IllegalStateException("會員已停用");
        }

        member.deactivate();
        memberRepository.save(member);

        log.info("停用帳號成功，memberId={}, email={}", member.getId(), member.getEmail());
    }

    private void validateRegisterInput(String name, String email, String password, String phone) {
        if (name.isBlank()) {
            throw new IllegalArgumentException("姓名不可空白");
        }

        if (email.isBlank()) {
            throw new IllegalArgumentException("Email 不可空白");
        }

        if (!email.contains("@")) {
            throw new IllegalArgumentException("Email 格式不正確");
        }

        if (password == null || password.isBlank()) {
            throw new IllegalArgumentException("密碼不可空白");
        }

        if (password.length() < 8) {
            throw new IllegalArgumentException("密碼至少需要 8 碼");
        }

        if (phone.isBlank()) {
            throw new IllegalArgumentException("電話不可空白");
        }
    }

    private String normalizeEmail(String email) {
        if (email == null) {
            return "";
        }
        return email.trim().toLowerCase();
    }

    private String normalizeText(String text) {
        if (text == null) {
            return "";
        }
        return text.trim();
    }
    public List<Member> findAllMembers() {
        log.info("開始查詢全部會員");

        return memberRepository.findAll()
                .stream()
                .sorted(Comparator.comparing(Member::getId))
                .toList();
    }

    public void deactivateByAdmin(String adminEmail, String targetEmail) {
        String normalizedAdminEmail = normalizeEmail(adminEmail);
        String normalizedTargetEmail = normalizeEmail(targetEmail);

        log.info("管理員開始停用會員，adminEmail={}, targetEmail={}", normalizedAdminEmail, normalizedTargetEmail);

        if (normalizedTargetEmail.isBlank()) {
            log.warn("管理員停用會員失敗，targetEmail 空白");
            throw new IllegalArgumentException("Email 不可空白");
        }

        if (normalizedAdminEmail.equals(normalizedTargetEmail)) {
            log.warn("管理員停用會員失敗，不可停用自己，adminEmail={}", normalizedAdminEmail);
            throw new IllegalArgumentException("不可停用自己的管理員帳號");
        }

        Member member = memberRepository.findByEmail(normalizedTargetEmail)
                .orElseThrow(() -> {
                    log.warn("管理員停用會員失敗，會員不存在，targetEmail={}", normalizedTargetEmail);
                    return new IllegalArgumentException("會員不存在");
                });

        if (member.getRole() == MemberRole.ADMIN) {
            log.warn("管理員停用會員失敗，不可停用管理員帳號，targetEmail={}", normalizedTargetEmail);
            throw new IllegalArgumentException("不可停用管理員帳號");
        }

        if (!member.isActive()) {
            log.warn("管理員停用會員失敗，會員已停用，targetEmail={}", normalizedTargetEmail);
            throw new IllegalStateException("會員已停用");
        }

        member.deactivate();
        memberRepository.save(member);

        log.info("管理員停用會員成功，memberId={}, targetEmail={}", member.getId(), member.getEmail());
    }
}