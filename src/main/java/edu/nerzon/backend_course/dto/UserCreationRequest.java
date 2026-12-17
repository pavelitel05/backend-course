package edu.nerzon.backend_course.dto;

public record UserCreationRequest(
        String username,
        String password,
        Integer age
) {
}
