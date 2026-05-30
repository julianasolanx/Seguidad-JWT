package com.javeriana.auth_server.controllers;

import com.javeriana.auth_server.dto.LoginRequest;
import com.javeriana.auth_server.dto.LoginResponse;
import com.javeriana.auth_server.service.JwtService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final JwtService jwtService;

    // Usuarios en memoria (en producción: base de datos)
    private static final Map<String, String> USERS = Map.of(
            "admin", "admin123",
            "user", "user123");

    private static final Map<String, List<String>> USER_ROLES = Map.of(
            "admin", List.of("ROLE_ADMIN", "ROLE_USER"),
            "user", List.of("ROLE_USER"));

    public AuthController(JwtService jwtService) {
        this.jwtService = jwtService;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        String storedPassword = USERS.get(request.username());

        if (storedPassword == null || !storedPassword.equals(request.password())) {
            return ResponseEntity.status(401)
                    .body(Map.of("error", "Credenciales inválidas"));
        }

        List<String> roles = USER_ROLES.getOrDefault(request.username(), List.of());
        String token = jwtService.generateToken(request.username(), roles);

        return ResponseEntity.ok(new LoginResponse(token, 3600000));
    }
}