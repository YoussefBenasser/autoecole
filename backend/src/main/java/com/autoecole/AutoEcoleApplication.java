package com.autoecole;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

/**
 * Main application class for Auto-École Management Platform
 * 
 * @author Auto-École Team
 * @version 1.0.0
 */
@SpringBootApplication
@EnableJpaAuditing
public class AutoEcoleApplication {

    public static void main(String[] args) {
        SpringApplication.run(AutoEcoleApplication.class, args);
    }
}
