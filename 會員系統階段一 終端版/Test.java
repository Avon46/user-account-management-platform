import data.*;

public class Test {
    public static void main(String[] args){
        MemberRepository repo = new MemoryMemberRepository();
        MemberService service = new MemberService(repo);
        System.out.println("=== 註冊 ===");
        Member m1 = service.register("鄭", "Huan35922885@gmail.com", "Huan11495858", "0920511763", MemberVip.VIP);
        Member m2 = service.register("鄭偉呈", "as55001660@gmail.com", "As44856650", "0920511763", MemberVip.NOTVIP);
        System.out.println(m1);
        System.out.println(m2);
        System.out.println("=== 重複 Email 註冊測試 ===");
        try {
            service.register("重複", "huan35922885@gmail.com", "xxxxxxxx", "0999999999", MemberVip.NOTVIP);
        } catch (IllegalArgumentException e) {
            System.out.println("錯誤: " + e.getMessage());
        }
        System.out.println("=== 登入 ===");
        Member login = service.login("Huan35922885@gmail.com","Huan11495858");
        System.out.println("登入成功: " + login.getName());
        System.out.println("=== 密碼錯誤登入 ===");
        try {
            service.login("huan35922885@gmail.com", "wro");
        } catch (IllegalArgumentException e) {
            System.out.println("錯誤: " + e.getMessage());
        }
        System.out.println("=== 更新資料 ===");
        Member updated = service.updateProfile("Huan35922885@gmail.com", "鄭桓", "0920511762");
        System.out.println(updated);
        System.out.println("=== 停用後登入 ===");
        service.deactivate("huan35922885@gmail.com");
        try{
            service.login("huan35922885@gmail.com","Huan11495858");
        }catch(IllegalArgumentException e){
            System.out.println("錯誤: "+ e.getMessage());
        }
    }
}