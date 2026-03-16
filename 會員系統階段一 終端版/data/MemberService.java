package data;

import java.util.List;

public class MemberService {
    private final MemberRepository repository;

    public MemberService(MemberRepository repository) {
        this.repository = repository;
    }

    // TODO 1 註冊
    public Member register(String name, String email, String password, String phone,MemberVip vip) {
        // 1 檢查輸入
        // 2 檢查 email 是否已存在
        // 3 建立 Member 或 Vip
        // 4 repository.save
        validateRegisterInput(name, email, password, phone);
        String normalizedEmail = normalizeEmail(email);
        if (repository.findByEmail(normalizedEmail) != null) {
            throw new IllegalArgumentException("此 Email 已註冊");}
        Long id = repository.nextId();
        Member member = new Member(
            id,
            name.strip(),
            normalizedEmail,
            password,
            phone.strip(),
            MemberStatus.ACTIVE,
            MemberRole.USER,
            vip == null ? MemberVip.NOTVIP : vip
        );
        return repository.save(member);
    }
    public Member createAdmin(String name, String email, String password, String phone) {
        validateRegisterInput(name, email, password, phone);
        String normalizedEmail = normalizeEmail(email);

        if (repository.findByEmail(normalizedEmail) != null) {
            throw new IllegalArgumentException("此 Email 已註冊");
        }

        Long id = repository.nextId();

        Member admin = new Member(
                id,
                name.strip(),
                normalizedEmail,
                password,
                phone.strip(),
                MemberStatus.ACTIVE,
                MemberRole.ADMIN,
                MemberVip.VIP
        );

        return repository.save(admin);
    }

    // TODO 2 登入
    public Member login(String email, String password) {
        // 1 repository.findByEmail
        // 2 檢查 isActive
        // 3 檢查密碼
        String normalizedEmail = normalizeEmail(email);
        Member member=repository.findByEmail(normalizedEmail);
        if (member==null){
            throw new IllegalArgumentException("帳號不存在");
        }
        if(!member.isActive()){
            throw new IllegalArgumentException("帳號已停用");
        }
        if(password == null || !member.getPassword().equals(password)){
            throw new IllegalArgumentException("密碼錯誤");
        }
        return member;

    }

    // TODO 3 更新資料
    public Member updateProfile(String email, String name, String phone) {
        // 1 找會員
        // 2 更新
        // 3 save
        String normalizedEmail = normalizeEmail(email);
        Member member = repository.findByEmail(normalizedEmail);
        if(member == null){
            throw new IllegalArgumentException("帳號不存在");
        }
        member.updateProfile(name, phone);
        return repository.save(member);
    }
    public Member changePassword(String email, String oldPassword, String newPassword) {
        String normalizedEmail = normalizeEmail(email);

        Member member = repository.findByEmail(normalizedEmail);
        if (member == null) {
            throw new IllegalArgumentException("帳號不存在");
        }

        if (!member.isActive()) {
            throw new IllegalArgumentException("帳號已停用");
        }

        if (oldPassword == null || !member.getPassword().equals(oldPassword)) {
            throw new IllegalArgumentException("舊密碼錯誤");
        }

        if (newPassword == null || newPassword.trim().length() < 8) {
            throw new IllegalArgumentException("新密碼至少 8 碼");
        }

        member.changePassword(newPassword);
        return repository.save(member);
    }


    // TODO 4 停用
    public void deactivate(String email) {
        // 1 找會員
        // 2 deactivate
        // 3 save
        String normalizedEmail = normalizeEmail(email);
        Member member = repository.findByEmail(normalizedEmail);
        if (member == null) {
            throw new IllegalArgumentException("帳號不存在");}
        member.deactivate();
        repository.save(member);
    }
    private void validateRegisterInput(String name, String email, String password, String phone){
        if (isBlank(name)) throw new IllegalArgumentException("姓名不可空白");
        if (isBlank(email)) throw new IllegalArgumentException("信箱不可空白");
        if (!email.contains("@")) throw new IllegalArgumentException("信箱格式不正確");
        if (isBlank(password)||password.length() < 8) throw new IllegalArgumentException("密碼至少8個字");
        if (isBlank(phone)) throw new IllegalArgumentException("手機號碼不可空白");
    }
    private boolean isBlank(String s) {
        return s == null || s.strip().isEmpty();
    }
    private String normalizeEmail(String email) {
        if (isBlank(email)) {
            throw new IllegalArgumentException("Email 不可空白");
        }
        return email.trim().toLowerCase();
    }
    public Member findByEmail(String email) {
        String normalizedEmail = normalizeEmail(email);
        Member member = repository.findByEmail(normalizedEmail);
        if (member == null) {
            throw new IllegalArgumentException("帳號不存在");
        }
        return member;
    }
    public List<Member> listAllMembers(Member currentUser){
        ensureAdmin(currentUser);
        return repository.findAll();
    }
    public void deactivateByAdmin(Member currentUser, String targetEmail) {
        ensureAdmin(currentUser);

        String normalized = normalizeEmail(targetEmail);
        Member target = repository.findByEmail(normalized);
        if (target == null) {
            throw new IllegalArgumentException("目標帳號不存在");
        }

        target.deactivate();
        repository.save(target);
    }
    private void ensureAdmin(Member currentUser) {
        if (currentUser == null) {
            throw new IllegalStateException("請先登入");
        }
        if (currentUser.getRole() != MemberRole.ADMIN) {
            throw new IllegalArgumentException("權限不足 需要 ADMIN");
        }
    }

    public Member setVipStatus(Member currentUser, String targetEmail, MemberVip newVipStatus) {
        ensureAdmin(currentUser);

        String normalized = normalizeEmail(targetEmail);
        Member target = repository.findByEmail(normalized);

        if (target == null) {
            throw new IllegalArgumentException("目標帳號不存在");
        }

        if (newVipStatus == null) {
            throw new IllegalArgumentException("VIP 狀態不可空白");
        }

        target.setVip(newVipStatus);

        return repository.save(target);

    }

}

