package com.recoia.user_service.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

import javax.crypto.SecretKey;
import java.util.Date;

import org.springframework.beans.factory.annotation.Value;

import org.springframework.stereotype.Service;

@Service
public class JwtService {

    // Clé secrète Base64 de démonstration.
    // À déplacer dans une variable d'environnement avant déploiement.
    @Value("${app.jwt.secret}")
    private String secretKey;

    // Durée de validité : 24 heures
    private static final long EXPIRATION_TIME = 1000 * 60 * 60 * 24;

    private SecretKey getSigningKey() {
        byte[] keyBytes = Decoders.BASE64.decode(secretKey);
        return Keys.hmacShaKeyFor(keyBytes);
    }

    // Générer un token JWT
    public String generateToken(String email, String role) {
        Date now = new Date();
        Date expiration = new Date(now.getTime() + EXPIRATION_TIME);

        return Jwts.builder()
                .subject(email)
                .claim("role", role)
                .issuedAt(now)
                .expiration(expiration)
                .signWith(getSigningKey())
                .compact();
    }

    // Extraire l'email du token
    public String extractEmail(String token) {
        return extractAllClaims(token).getSubject();
    }

    // Vérifier la validité du token
    public boolean isTokenValid(String token, String email) {
        try {
            return extractEmail(token).equals(email)
                    && extractAllClaims(token).getExpiration().after(new Date());
        } catch (Exception e) {
            return false;
        }
    }

    private Claims extractAllClaims(String token) {
        return Jwts.parser()
                .verifyWith(getSigningKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    // Extraire le rôle du token
    public String extractRole(String token) {
        return extractAllClaims(token).get("role", String.class);
    }
}
