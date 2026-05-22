package com.tapisserie.dto;

import com.tapisserie.model.Role;
import com.tapisserie.model.User;

/** Public representation of a user (no password). */
public record UserDto(
        Long id,
        String fullname,
        String email,
        String phone,
        String address,
        Role role
) {
    public static UserDto from(User u) {
        return new UserDto(u.getId(), u.getFullname(), u.getEmail(), u.getPhone(), u.getAddress(), u.getRole());
    }
}
