package com.alan.leetcoding;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import io.github.cdimascio.dotenv.Dotenv;
import io.github.cdimascio.dotenv.DotenvEntry;


@SpringBootApplication
@RestController
public class LeetCoding {
    public static void main(String[] args) {
        Dotenv dotenv = Dotenv.load();
        for (DotenvEntry pair : dotenv.entries()) {
            System.setProperty(pair.getKey(), pair.getValue());
        }

        SpringApplication.run(LeetCoding.class, args);
    }

    @GetMapping("/hello")
    public String helloWorld() {
        return "Hello, World!";
    }

}
