package com.tapisserie;

import com.tapisserie.model.Role;
import com.tapisserie.model.User;
import com.tapisserie.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/** Starts the app with the "docker" profile (on H2) to check how a real deployment behaves. */
class DeploymentConfigTests {

    private static final String ADMIN = "admin@tapisserie.com";
    private static final String JWT = "--APP_JWT_SECRET=a-test-only-secret-of-at-least-32-characters";

    private final String db = "jdbc:h2:mem:" + UUID.randomUUID() + ";DB_CLOSE_DELAY=-1;MODE=PostgreSQL";

    @Test
    void refusesToStartWithoutAJwtSecret() {
        assertThatThrownBy(() -> start("--APP_ADMIN_PASSWORD=chosen-password"))
                .hasStackTraceContaining("APP_JWT_SECRET");
    }

    @Test
    void refusesToStartWithoutAnAdminPassword() {
        assertThatThrownBy(() -> start(JWT)).hasStackTraceContaining("APP_ADMIN_PASSWORD");
        assertThatThrownBy(() -> start(JWT, "--APP_ADMIN_PASSWORD="))
                .hasStackTraceContaining("APP_ADMIN_PASSWORD");
    }

    @Test
    void createsTheAdminButNoDemoClient() {
        try (var app = start(JWT, "--APP_ADMIN_PASSWORD=chosen-password")) {
            assertThat(adminPasswordIs(app, "chosen-password")).isTrue();
            assertThat(app.getBean(UserRepository.class).findByRole(Role.CLIENT)).isEmpty();
        }
    }

    @Test
    void replacesAnOldAdminPasswordOnRestart() {
        start(JWT, "--APP_ADMIN_PASSWORD=admin123").close();
        try (var app = start(JWT, "--APP_ADMIN_PASSWORD=chosen-password")) {
            assertThat(adminPasswordIs(app, "chosen-password")).isTrue();
            assertThat(adminPasswordIs(app, "admin123")).isFalse();
        }
    }

    private boolean adminPasswordIs(ConfigurableApplicationContext app, String password) {
        User admin = app.getBean(UserRepository.class).findByEmail(ADMIN).orElseThrow();
        return app.getBean(PasswordEncoder.class).matches(password, admin.getPassword());
    }

    private ConfigurableApplicationContext start(String... args) {
        List<String> all = new ArrayList<>(List.of(args));
        all.addAll(List.of(
                "--spring.profiles.active=docker",
                "--server.port=0",
                "--spring.datasource.url=" + db,
                "--spring.datasource.username=sa",
                "--spring.datasource.password=",
                "--spring.datasource.driver-class-name=org.h2.Driver",
                "--spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.H2Dialect"));
        return new SpringApplicationBuilder(TapisserieApplication.class).run(all.toArray(String[]::new));
    }
}
