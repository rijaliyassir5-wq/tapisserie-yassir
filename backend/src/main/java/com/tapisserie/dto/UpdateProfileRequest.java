package com.tapisserie.dto;

import jakarta.validation.constraints.NotBlank;

public record UpdateProfileRequest(
        @NotBlank String fullname,
        String phone,
        String address
) {}
