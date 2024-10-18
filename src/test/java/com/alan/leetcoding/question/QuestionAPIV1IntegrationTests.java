package com.alan.leetcoding.question;

import static com.alan.tools.StaticMethods.sendHttpRequest;
import static com.alan.tools.StaticMethods.traceIfException;
import static org.junit.jupiter.api.Assertions.assertEquals;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import io.github.cdimascio.dotenv.Dotenv;
import io.github.cdimascio.dotenv.DotenvEntry;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import java.net.URI;
import java.net.http.HttpResponse;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class QuestionAPIV1IntegrationTests {

    @LocalServerPort
    private int port;
    @Autowired
    private QuestionRepository questionRepository;
    private URI uri;

    @DynamicPropertySource
    static void dynamicProperties(DynamicPropertyRegistry registry) {
        Dotenv dotenv = Dotenv.configure().filename(".env.testing").load();
        for (DotenvEntry pair : dotenv.entries()) {
            registry.add(pair.getKey(), () -> pair.getValue());
        }
    }

    @BeforeEach
    void clearDatabase() {
        questionRepository.deleteAll();
        uri = traceIfException(() -> new URI("http", null, "localhost", port, "/api/v1/questions", null, null));
    }

    @Test
    void testUserCreatedMatchesInput() {
        ObjectNode requestJson = new ObjectMapper().createObjectNode()
            .put("id", 5)
            .put("url", "dfsd");
        ObjectNode expectedResponseJson = requestJson.deepCopy()
            .putNull("timesReviewed")
            .putNull("reviewDueDate");
        HttpResponse<String> response = sendHttpRequest("POST", uri, requestJson);
        assertEquals(response.body(), expectedResponseJson.toString());
    }
}
