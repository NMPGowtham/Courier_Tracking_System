package com.cts.models;

public class UserDetailsModel {
    private String email = "";
    private String uname = "";
    private String phone = "";
    private String role = "";
    private String status = "";
    private int uid;
    private String password;
    private boolean log_in = false;

    public UserDetailsModel(String email,String password, String uname, String phone, String role,String status, int uid) {
        this.email = email;
        this.password = password;
        this.uname = uname;
        this.phone = phone;
        this.role = role;
        this.status = status;
        this.uid = uid;
    }

    public UserDetailsModel() { 
        this.email = "";
        this.uname = "";
        this.phone = "";
        this.role = "";
        this.status = "";
    }

    public void setEmail(String email){
        this.email = email;
    }
    public void setPassword(String password){
        this.password = password;
    }
    public void setUsername(String usr){
        this.uname = usr;
    }
    public void setPhone(String phone){
        this.phone = phone;
    }
    public void setRole(String role){
        this.role = role;
    }
    public void setStatus(String status){
        this.status = status;
    }
    public void setUid(int uid){
        this.uid = uid;
    }
    public void setlogin(boolean log_in){
        this.log_in = log_in;
    }

    public String getUsername(){
        return this.uname;
    }
    public String getEmail(){
        return this.email;
    }
    public String getPassword(){
        return this.password;
    }
    public String getPhone(){
        return this.phone;
    }
    public String getRole(){
        return this.role;
    }
    public String getStatus(){
        return this.status;
    }
    public int getUid(){
        return this.uid;
    }
    public boolean getlogin(){
        return this.log_in;
    }
}
