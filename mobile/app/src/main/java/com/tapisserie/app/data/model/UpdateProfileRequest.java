package com.tapisserie.app.data.model;

public class UpdateProfileRequest {
    public String fullname;
    public String phone;
    public String address;

    public UpdateProfileRequest(String fullname, String phone, String address) {
        this.fullname = fullname;
        this.phone = phone;
        this.address = address;
    }
}
