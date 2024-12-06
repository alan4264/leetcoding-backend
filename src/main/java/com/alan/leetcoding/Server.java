package com.alan.leetcoding;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.RestController;
import io.github.cdimascio.dotenv.Dotenv;


@SpringBootApplication
@RestController
public class Server {
    public static void main(String[] args) {
        Dotenv.configure()
            .directory("D:/Projects/leetcoding/backend")
            .filename(".env")
            .systemProperties().load();
        String message =    """
                            leetcoding-backend, %s environment, is now running...
                            
                            """.formatted(System.getProperty("spring.profiles.active"));
        System.out.print(message);
        SpringApplication.run(Server.class, args);
    }
}
