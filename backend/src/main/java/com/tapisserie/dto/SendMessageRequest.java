package com.tapisserie.dto;

import jakarta.validation.constraints.NotNull;

/** A chat message being sent. content or image (or both) should be present. */
public record SendMessageRequest(
        @NotNull Long receiverId,
        String content,
        String image
) {}
