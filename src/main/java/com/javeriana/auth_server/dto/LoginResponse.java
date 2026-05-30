package com.javeriana.auth_server.dto;

public record LoginResponse(
    String token,
    String type,
    long expiresIn
    ) {
    public LoginResponse(String token, long expiresIn) {
        this(token, "Bearer", expiresIn);
    }
}