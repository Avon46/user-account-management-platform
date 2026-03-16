package com.ahuan.memberapi.model;

public class Member {
    private Long id;
    private String name;
    private String email;
    private String password;
    private String phone;
    private MemberStatus status;
    private MemberRole role;
    private MemberVip vipStatus;

    public Member(Long id,String name,String email,String password,String phone,MemberStatus status,MemberRole role,MemberVip vipStatus){
        this.id = id;
        this.name = name;
        this.email = email;
        this.password = password;
        this.phone = phone;
        this.status = status;
        this.role = role;
        this.vipStatus=vipStatus;
    }

    public Long getId(){
        return id;
    }

    public String getName(){
        return name;
    }

    public String getEmail(){
        return email;
    }

    public String getPassword(){
        return password;
    }

    public String getMaskedPassword(){
        return passwordHide(password);
    }

    public String getPhone(){
        return phone;
    }

    public MemberStatus getStatus(){
        return status;
    }
    
    public MemberRole getRole(){
        return role;
    }
    
    public MemberVip getVipStatus() {
        return vipStatus;
    }

    public static String passwordHide(String password){
        if(password == null){
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < password.length(); i++){
            sb.append('*');
        }
        return sb.toString();
    }
    @Override
    public String toString(){
        return "Member{id = " + id +
        " , name = '" + name +
        "' , email = '" + email +
        "' , password = '" + getMaskedPassword() +
        "' , phone = '" + phone +
        "' , status = '" + status +
        "' , Vip = '" + vipStatus +
        "' ，Role =  '" +  role +"' }"
       ;
    }
    
    public void updateProfile(String name,String phone){
        if(name != null && !name.strip().isEmpty()){
            this.name = name;
        }
        if(phone != null && !phone.strip().isEmpty()){
            this.phone = phone;
        }
    }
    public void changePassword(String newPassword) {
        this.password = newPassword;
    }

    public void deactivate(){
        this.status = MemberStatus.INACTIVE;
    }
    
    public boolean isActive(){
        return this.status == MemberStatus.ACTIVE;
    }
    public void setVipStatus(MemberVip vipStatus) {
        this.vipStatus = vipStatus;
    }
}

