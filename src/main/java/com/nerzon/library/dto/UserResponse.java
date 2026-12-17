package com.nerzon.library.dto;

import com.nerzon.library.entity.user.Role;
import com.nerzon.library.entity.user.User;

import java.time.Instant;

public record UserResponse(
        Long id,
        String firstName,
        String lastName,
        String email,
        Role role,
        Instant registeredAt
) {
    public static UserResponse from(User user) {
        return new UserResponse(
                user.getId(),
                user.getFirstName(),
                user.getLastName(),
                user.getEmail(),
                user.getRole(),
                user.getRegisteredAt()
        );
    }
}