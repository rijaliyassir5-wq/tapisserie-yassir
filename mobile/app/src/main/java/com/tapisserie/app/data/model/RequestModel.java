package com.tapisserie.app.data.model;

/** Matches the backend RequestDto. */
public class RequestModel {
    public long id;
    public long userId;
    public String userFullname;
    public String userPhone;
    public String roomType;
    public Double width;
    public Double height;
    public Double length;
    public String image;
    public Double latitude;
    public Double longitude;
    public String status;     // PENDING | VALIDATED | IN_DELIVERY | COMPLETED
    public String createdAt;
}
