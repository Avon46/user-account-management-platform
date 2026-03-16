import data.*;
import java.util.Scanner;

public class App {
    public static void main(String[] args){
        MemberRepository repo = new MemoryMemberRepository();
        MemberService service = new MemberService(repo);
        Scanner sc = new Scanner(System.in);
        Member currentUser = null;
        service.createAdmin("Admin", "admin@example.com", "admin123", "0900000000");
        System.out.println();
        System.out.println("已建立預設管理員：admin@example.com / admin123");

        while(true){
            printMenu(currentUser);

            String input = sc.nextLine().trim();
            if(input.isEmpty()){
                System.out.println("請輸入選項");
                continue;
            }

            int choice;
            try{
                choice = Integer.parseInt(input);
            }catch(NumberFormatException e){
                System.out.println("選項必須是數字");
                continue;
            }

            try{
                switch(choice){
                    case 1 -> {
                        System.out.println("姓名: ");
                        String name = sc.nextLine();

                        System.out.println("Email: ");
                        String email = sc.nextLine();

                        System.out.println("密碼: ");
                        String password = sc.nextLine();

                        System.out.println("電話: ");
                        String phone = sc.nextLine();

                        System.out.println("VIP 狀態 輸入 VIP 或 NOTVIP");
                        String vipText = sc.nextLine().trim().toUpperCase();
                        MemberVip vip = vipText.isEmpty() ? MemberVip.NOTVIP : MemberVip.valueOf(vipText);

                        Member created = service.register(name, email, password, phone, vip);
                        System.out.println("註冊成功");
                        System.out.println(created);
                    }
                    case 2 -> {
                        System.out.println("Email: ");
                        String email = sc.nextLine();

                        System.out.println("密碼: ");
                        String password = sc.nextLine();

                        currentUser = service.login(email, password);
                        System.out.println("登入成功 歡迎 " + currentUser.getName());
                    }
                    case 3 -> {
                        ensureLogin(currentUser);
                        System.out.println("目前登入資料");
                        System.out.println(currentUser);
                    }
                    case 4 -> {
                        ensureLogin(currentUser);

                        System.out.println("新姓名 留空表示不修改: ");
                        String name = sc.nextLine();

                        System.out.println("新電話 留空表示不修改: ");
                        String phone = sc.nextLine();

                        currentUser = service.updateProfile(currentUser.getEmail(), name, phone);
                        System.out.println("更新完成");
                        System.out.println(currentUser);
                    }
                    case 5 -> {
                        ensureLogin(currentUser);

                        service.deactivate(currentUser.getEmail());
                        System.out.println("帳號已停用，將自動登出");
                        currentUser = null;
                    }
                    case 6 -> {
                        currentUser = null;
                        System.out.println("已登出");
                    }
                    case 7 -> {
                        System.out.println("Bye");
                        sc.close();
                        return;
                    }
                    case 8 ->{
                        ensureLogin(currentUser);

                            System.out.println("請輸入舊密碼: ");
                            String oldPassword = sc.nextLine();

                            System.out.println("請輸入新密碼: ");
                            String newPassword = sc.nextLine();

                            System.out.println("請輸入第二次新密碼: ");
                            String newPassword2 = sc.nextLine();
                            
                            if(!newPassword.equals(newPassword2)){
                                throw new IllegalArgumentException("新密碼不一致");
                            }
                            currentUser = service.changePassword(currentUser.getEmail(), oldPassword, newPassword);
                            System.out.println("密碼更新成功");
                            System.out.println("請重新登入");
                            currentUser = null;  
                    }
                    case 9 ->{
                        ensureLogin(currentUser);
                        System.out.println("=== 全部會員名單 ===");
                        for (Member m : service.listAllMembers(currentUser)) {
                            System.out.println(m);
                        }
                    }
                    case 10 ->{
                        ensureLogin(currentUser);
                        System.out.println("請輸入要停用的會員 Email: ");
                        String targetEmail = sc.nextLine();
                        service.deactivateByAdmin(currentUser, targetEmail);
                        System.out.println("停用完成");
                    }
                    case 11 ->{
                        ensureLogin(currentUser);

                        System.out.println("請輸入要設定的會員 Email: ");
                        String targetEmail = sc.nextLine();

                        System.out.println("請輸入 VIP 狀態 VIP 或 NOTVIP: ");
                        String vipText = sc.nextLine().trim().toUpperCase();

                        if (vipText.isEmpty()) {
                            throw new IllegalArgumentException("VIP 狀態不可空白");
                        }

                        MemberVip newVipStatus = MemberVip.valueOf(vipText);

                        Member updated = service.setVipStatus(currentUser, targetEmail, newVipStatus);
                        System.out.println("設定完成");
                        System.out.println(updated);
                    }
                    default -> System.out.println("沒有這個選項");
                }
            } catch (IllegalArgumentException e){
                System.out.println("錯誤: " + e.getMessage());
            } catch (IllegalStateException e){
                System.out.println("錯誤: " + e.getMessage());
            }
        }
    }

    private static void ensureLogin(Member currentUser){
        if(currentUser == null){
            throw new IllegalStateException("請先登入");
        }
    }

    private static void printMenu(Member currentUser) {
        System.out.println();
        System.out.println("========== 會員系統 ==========");
        if (currentUser == null) {
            System.out.println("狀態 未登入");
        } else {
            System.out.println("狀態 已登入 " + currentUser.getEmail());
        }
        System.out.println("1 註冊");
        System.out.println("2 登入");
        System.out.println("3 查看自己資料");
        System.out.println("4 更新姓名電話");
        System.out.println("5 停用帳號");
        System.out.println("6 登出");
        System.out.println("7 離開");
        System.out.println("8 修改密碼");
        System.out.println("9 管理員查看所有會員");
        System.out.println("10 管理員停用會員");
        System.out.println("11 修改VIP等級");
        System.out.println("請輸入選項");
    }
}