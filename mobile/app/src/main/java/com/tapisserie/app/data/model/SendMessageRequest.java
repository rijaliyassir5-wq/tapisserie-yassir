package com.tapisserie.app.data.model;

public class SendMessageRequest {
    public long receiverId;
    public String content;
    public String image;

    public SendMessageRequest(long receiverId, String content, String image) {
        this.receiverId = receiverId;
        this.content = content;
        this.image = image;
    }
}
