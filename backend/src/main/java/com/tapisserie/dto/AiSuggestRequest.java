package com.tapisserie.dto;

import jakarta.validation.constraints.NotBlank;

/** Inputs the mobile app sends to get an AI decoration suggestion. */
public record AiSuggestRequest(
        @NotBlank String roomType,
        String color,
        Double width,
        Double height,
        Double length
) {}
