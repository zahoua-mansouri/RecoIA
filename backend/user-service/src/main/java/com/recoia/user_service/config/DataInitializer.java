package com.recoia.user_service.config;

import com.recoia.user_service.entity.User;
import com.recoia.user_service.repository.UserRepository;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initStudents(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder) {

        return args -> {

            String[] names = {
                "Amine", "Sara", "Yasmine", "Mohamed", "Lina",
                "Ahmed", "Ines", "Karim", "Nour", "Samir"
            };

            String[] interests = {
                "Java, Spring Boot",
                "Python, Intelligence artificielle",
                "Data Science, Machine Learning",
                "Développement Web, Angular",
                "Réseaux, Cybersécurité"
            };

            String[] levels = {
                "Licence 3", "Master 1", "Master 2"
            };

            String[] formats = {
                "En ligne", "Présentiel", "Hybride"
            };

            for (int i = 1; i <= 30; i++) {

                String email = "student" + i + "@recoia.com";

                if (userRepository.existsByEmail(email)) {
                    continue;
                }

                User user = new User();

                user.setFullName(names[(i - 1) % names.length]
                        + " " + i);

                user.setEmail(email);
                user.setPassword(
                        passwordEncoder.encode("StudentRecoIA2026")
                );
                user.setRole("STUDENT");
                user.setAcademicLevel(levels[(i - 1) % levels.length]);
                user.setInterests(
                        interests[(i - 1) % interests.length]
                );
                user.setPreferredFormat(
                        formats[(i - 1) % formats.length]
                );

                userRepository.save(user);
            }

            System.out.println("30 étudiants de test vérifiés !");
        };
    }
}