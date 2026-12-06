package com.recoia.catalog_service.config;

import com.recoia.catalog_service.security.JwtAuthenticationFilter;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    private final JwtAuthenticationFilter jwtAuthenticationFilter;

    public SecurityConfig(JwtAuthenticationFilter jwtAuthenticationFilter) {
        this.jwtAuthenticationFilter = jwtAuthenticationFilter;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http)
            throws Exception {

        http
            .csrf(csrf -> csrf.disable())

            .sessionManagement(session ->
                session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
            )

            .authorizeHttpRequests(auth -> auth
                // Consultation publique des images des formations
                .requestMatchers("/uploads/formations/**").permitAll()

                // Consultation des formations
                .requestMatchers(
                    org.springframework.http.HttpMethod.GET,
                    "/api/formations/**"
                ).hasAnyRole("ADMIN", "STUDENT")

                // GraphQL : accessible aux utilisateurs authentifiés
                .requestMatchers("/graphql").hasAnyRole("ADMIN", "STUDENT")

                // Upload de médias : ADMIN uniquement
                .requestMatchers("/api/media/**").hasRole("ADMIN")

                // Import CSV / JSON : ADMIN uniquement
                .requestMatchers("/api/formations/import/**").hasRole("ADMIN")

                // Création, modification, suppression : ADMIN uniquement
                .requestMatchers(
                    org.springframework.http.HttpMethod.POST,
                    "/api/formations/**"
                ).hasRole("ADMIN")

                .requestMatchers(
                    org.springframework.http.HttpMethod.PUT,
                    "/api/formations/**"
                ).hasRole("ADMIN")

                .requestMatchers(
                    org.springframework.http.HttpMethod.DELETE,
                    "/api/formations/**"
                ).hasRole("ADMIN")

                // Tout le reste nécessite une authentification
                .anyRequest().authenticated()
            )

            .addFilterBefore(
                jwtAuthenticationFilter,
                UsernamePasswordAuthenticationFilter.class
            );

        return http.build();
    }
}