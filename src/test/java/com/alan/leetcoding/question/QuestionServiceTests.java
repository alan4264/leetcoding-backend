package com.alan.leetcoding.question;

import static org.junit.jupiter.api.Assertions.assertEquals;
import io.github.cdimascio.dotenv.Dotenv;
import io.github.cdimascio.dotenv.DotenvEntry;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;


@SpringBootTest
public class QuestionServiceTests {

    @DynamicPropertySource
    static void dynamicProperties(DynamicPropertyRegistry registry) {
        Dotenv dotenv = Dotenv.configure().filename(".env.testing").load();
        for (DotenvEntry pair : dotenv.entries()) {
            registry.add(pair.getKey(), () -> pair.getValue());
        }
    }

    @Test
    void test() {
        assertEquals(1, 1);
    }

}
