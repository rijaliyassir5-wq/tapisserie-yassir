package com.tapisserie.dto;

import com.tapisserie.model.Message;

import java.time.Instant;

public record MessageDto(
        Long id,
        Long senderId,
        Long receiverId,
        String content,
        String image,
        Instant createdAt
) {
    public static MessageDto from(Message m) {
        return new MessageDto(m.getId(), m.getSenderId(), m.getReceiverId(),
                m.getContent(), m.getImage(), m.getCreatedAt());
    }
}
