package com.alan.leetcoding;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.RestController;
import io.github.cdimascio.dotenv.Dotenv;


@SpringBootApplication
@RestController
public class Leetcoding {
    public static void main(String[] args) {
        // Try to determine spring profile from the environment, from outside the Java app.
        String profile = "development";
        String profileFromEnvironment = System.getenv("SPRING_PROFILES_ACTIVE");
        if (profileFromEnvironment != null) {
            profile = profileFromEnvironment;
        }

        // Set profile. Use env file accordingly.
        System.setProperty("spring.profiles.active", profile);
        Dotenv.configure()
            .directory("D:/Projects/leetcoding/backend")
            .filename(".env." + profile)
            .systemProperties().load();

        SpringApplication.run(Leetcoding.class, args);
    }
}
