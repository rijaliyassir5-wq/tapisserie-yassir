package com.tapisserie.dto;

/** Returned by login/register: the JWT plus the authenticated user. */
public record AuthResponse(
        String token,
        UserDto user
) {}
