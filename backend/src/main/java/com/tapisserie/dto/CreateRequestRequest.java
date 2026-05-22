package com.tapisserie.dto;

import jakarta.validation.constraints.NotBlank;

/** Payload sent by the mobile app to create a tapestry request. */
public record CreateRequestRequest(
        @NotBlank String roomType,
        Double width,
        Double height,
        Double length,
        String image,
        Double latitude,
        Double longitude
) {}
