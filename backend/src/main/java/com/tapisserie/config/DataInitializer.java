package com.tapisserie.config;

import com.tapisserie.model.Role;
import com.tapisserie.model.User;
import com.tapisserie.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

/**
 * Creates the admin account on first start, plus a demo client in local development.
 * The configured admin password always wins: changing it and restarting updates the account.
 */
@Configuration
public class DataInitializer {

    private static final Logger log = LoggerFactory.getLogger(DataInitializer.class);
    private static final String ADMIN_EMAIL = "admin@tapisserie.com";
    private static final String DEMO_CLIENT_EMAIL = "client@tapisserie.com";

    @Bean
    CommandLineRunner seed(UserRepository users, PasswordEncoder encoder,
                           @Value("${app.admin-password}") String adminPassword,
                           @Value("${app.demo-client-password:}") String demoClientPassword) {
        if (adminPassword.isBlank()) {
            throw new IllegalStateException("APP_ADMIN_PASSWORD must not be empty");
        }
        return args -> {
            seedAdmin(users, encoder, adminPassword);
            if (!demoClientPassword.isBlank() && !users.existsByEmail(DEMO_CLIENT_EMAIL)) {
                users.save(User.builder()
                        .fullname("Client Démo")
                        .email(DEMO_CLIENT_EMAIL)
                        .password(encoder.encode(demoClientPassword))
                        .phone("+212611111111")
                        .address("Rabat, Maroc")
                        .role(Role.CLIENT)
                        .build());
                log.info("Created demo client {}", DEMO_CLIENT_EMAIL);
            }
        };
    }

    private void seedAdmin(UserRepository users, PasswordEncoder encoder, String password) {
        User admin = users.findByEmail(ADMIN_EMAIL).orElseGet(() -> User.builder()
                .fullname("Support Tapisserie")
                .email(ADMIN_EMAIL)
                .phone("+212600000000")
                .address("Casablanca, Maroc")
                .role(Role.ADMIN)
                .build());
        if (admin.getId() == null || !encoder.matches(password, admin.getPassword())) {
            admin.setPassword(encoder.encode(password));
            users.save(admin);
            log.info("Admin account {} created or its password updated", ADMIN_EMAIL);
        }
    }
}
