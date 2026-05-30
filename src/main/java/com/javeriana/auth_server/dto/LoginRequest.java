package com.javeriana.auth_server.dto;

public record LoginRequest(
    String username,
    String password
    ) {
}