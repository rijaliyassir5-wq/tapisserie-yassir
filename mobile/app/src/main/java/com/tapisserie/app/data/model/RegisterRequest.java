package com.tapisserie.app.data.model;

public class RegisterRequest {
    public String fullname;
    public String email;
    public String password;
    public String phone;
    public String address;

    public RegisterRequest(String fullname, String email, String password, String phone, String address) {
        this.fullname = fullname;
        this.email = email;
        this.password = password;
        this.phone = phone;
        this.address = address;
    }
}
