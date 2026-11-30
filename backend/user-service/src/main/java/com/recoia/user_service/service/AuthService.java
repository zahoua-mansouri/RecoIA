package com.recoia.user_service.service;

import com.recoia.user_service.entity.User;
import com.recoia.user_service.repository.UserRepository;
import com.recoia.user_service.security.JwtService;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthService(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder,
            JwtService jwtService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    // Inscription
    public String register(User user) {

        if (userRepository.existsByEmail(user.getEmail())) {
            throw new RuntimeException("Cet email existe déjà !");
        }

        user.setPassword(passwordEncoder.encode(user.getPassword()));

        // Par défaut, les inscriptions publiques sont des étudiants.
        user.setRole("STUDENT");

        userRepository.save(user);

        return jwtService.generateToken(
                user.getEmail(),
                user.getRole()
        );
    }

    // Connexion
    public String login(String email, String password) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("Email ou mot de passe incorrect"));

        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new RuntimeException("Email ou mot de passe incorrect");
        }

        return jwtService.generateToken(
                user.getEmail(),
                user.getRole()
        );
    }

    public User createAdmin(User user) {

        if (userRepository.existsByEmail(user.getEmail())) {
            throw new RuntimeException("Cet email existe déjà !");
        }

        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRole("ADMIN");

        return userRepository.save(user);
    }
}
