package com.tapisserie.dto;

/** A chat partner summary shown in the admin's conversation list. */
public record ConversationDto(
        Long userId,
        String fullname,
        String email,
        String lastMessage,
        java.time.Instant lastMessageAt
) {}
