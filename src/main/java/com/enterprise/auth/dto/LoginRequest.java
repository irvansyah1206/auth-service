package com.enterprise.auth.dto;

public record LoginRequest(
        String username,
        String Password
) {
}
