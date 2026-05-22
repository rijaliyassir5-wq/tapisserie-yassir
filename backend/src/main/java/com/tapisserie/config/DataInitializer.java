package com.tapisserie.config;

import com.tapisserie.model.Role;
import com.tapisserie.model.User;
import com.tapisserie.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

/** Seeds a default admin and a demo client on first start so the app is usable immediately. */
@Configuration
public class DataInitializer {

    private static final Logger log = LoggerFactory.getLogger(DataInitializer.class);

    @Bean
    CommandLineRunner seed(UserRepository users, PasswordEncoder encoder) {
        return args -> {
            if (!users.existsByEmail("admin@tapisserie.com")) {
                users.save(User.builder()
                        .fullname("Support Tapisserie")
                        .email("admin@tapisserie.com")
                        .password(encoder.encode("admin123"))
                        .phone("+212600000000")
                        .address("Casablanca, Maroc")
                        .role(Role.ADMIN)
                        .build());
                log.info("Seeded admin account: admin@tapisserie.com / admin123");
            }
            if (!users.existsByEmail("client@tapisserie.com")) {
                users.save(User.builder()
                        .fullname("Client Démo")
                        .email("client@tapisserie.com")
                        .password(encoder.encode("client123"))
                        .phone("+212611111111")
                        .address("Rabat, Maroc")
                        .role(Role.CLIENT)
                        .build());
                log.info("Seeded demo client: client@tapisserie.com / client123");
            }
        };
    }
}
