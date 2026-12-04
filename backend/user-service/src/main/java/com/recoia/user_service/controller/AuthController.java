package com.recoia.user_service.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.recoia.user_service.entity.User;
import com.recoia.user_service.service.AuthService;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    // Inscription
    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@RequestBody User user) {

        String token = authService.register(user);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(new AuthResponse(token, "Inscription réussie"));
    }

    // Connexion
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(
            @RequestBody LoginRequest request) {

        String token = authService.login(
                request.email(),
                request.password()
        );

        return ResponseEntity.ok(
                new AuthResponse(token, "Connexion réussie")
        );
    }

    // DTO pour la connexion
    public record LoginRequest(
            String email,
            String password
    ) {}

    // Réponse contenant le JWT
    public record AuthResponse(
            String token,
            String message
    ) {}
}
