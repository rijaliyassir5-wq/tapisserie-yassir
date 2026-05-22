package com.tapisserie.app.data.model;

public class AiSuggestRequest {
    public String roomType;
    public String color;
    public Double width;
    public Double height;
    public Double length;

    public AiSuggestRequest(String roomType, String color, Double width, Double height, Double length) {
        this.roomType = roomType;
        this.color = color;
        this.width = width;
        this.height = height;
        this.length = length;
    }
}
