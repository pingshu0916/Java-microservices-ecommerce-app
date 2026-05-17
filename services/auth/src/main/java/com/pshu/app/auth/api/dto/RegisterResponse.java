package com.pshu.app.auth.api.dto;

public record RegisterResponse(
        Long id,
        String customerId,
        String username,
        String email
) {
}