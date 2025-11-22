package com.github.Lemuen0521;

public class User {
    //属性：用户名、密码、身份证号码、手机号码
    private String name;
    private String password;
    private String idCard;
    private String phoneNumber;

    public User(){}
    public User(String name, String password, String idCard, String phoneNumber) {
        this.name = name;
        this.password = password;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getIdCard() {
        return idCard;
    }

    public void setIdCard(String idCard) {
        this.idCard = idCard;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
}
