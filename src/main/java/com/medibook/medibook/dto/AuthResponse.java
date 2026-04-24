package com.medibook.medibook.dto;

public record AuthResponse (
        String accessToken,
        String tokenType,
        Long userId,
        String email,
        String role
) {}
