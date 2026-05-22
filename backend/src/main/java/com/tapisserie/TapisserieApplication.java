package com.tapisserie;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Entry point of the Tapisserie App backend.
 * Exposes a REST API consumed by the Android mobile app and the React admin dashboard.
 */
@SpringBootApplication
public class TapisserieApplication {

    public static void main(String[] args) {
        SpringApplication.run(TapisserieApplication.class, args);
    }
}
