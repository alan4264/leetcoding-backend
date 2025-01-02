package com.alan.leetcoding;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import io.github.cdimascio.dotenv.Dotenv;
import static com.alan.tools.StaticMethods.printRunningMessage;


@SpringBootApplication
public class Server {
    public static void main(String[] args) {
        Dotenv.configure()
            .directory("D:/Projects/leetcoding/backend")
            .filename(".env")
            .systemProperties().load();
        printRunningMessage();
        SpringApplication.run(Server.class, args);
    }
}
