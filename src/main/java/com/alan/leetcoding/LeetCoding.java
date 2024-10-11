package com.alan.leetcoding;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import io.github.cdimascio.dotenv.Dotenv;


@SpringBootApplication
@RestController
public class Leetcoding {
    public static void main(String[] args) {
        String environment = System.getProperty("spring.profiles.active");
        Dotenv.configure().filename(".env." + environment).systemProperties().load();

        SpringApplication.run(Leetcoding.class, args);
    }

    @GetMapping("/hello")
    public String helloWorld() {
        return "Hello, World!";
    }

}
