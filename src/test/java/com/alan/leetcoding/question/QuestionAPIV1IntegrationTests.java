package com.alan.leetcoding.question;

import static com.alan.tools.Http.sendHttpRequest;
import static com.alan.tools.StaticMethods.traceIfException;
import static com.alan.tools.StaticMethods.assertResponseBodyIs;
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
import java.time.LocalDate;
import org.springframework.web.util.UriComponentsBuilder;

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
    void testCreateQuestionThatQuestionCreatedMatchesInput() {
        ObjectNode requestJson = new ObjectMapper().createObjectNode()
            .put("id", 6)
            .put("url", "dfsd");
        HttpResponse<String> response = sendHttpRequest("POST", uri, requestJson);
        ObjectNode expectedResponseJson = requestJson.deepCopy()
            .putNull("timesReviewed")
            .putNull("reviewDueDate");
        assertResponseBodyIs(response, expectedResponseJson);
    }

    @Test
    void testGetQuestionThatResultMatchesDataInDatabase() {
        UriComponentsBuilder getURI = UriComponentsBuilder.fromUri(uri).path("/{id}");
        int id = 4;
        ObjectNode requestJson = new ObjectMapper().createObjectNode()
            .put("id", id)
            .put("url", "dfsd");
        sendHttpRequest("POST", uri, requestJson);

        HttpResponse<String> response = sendHttpRequest("GET", getURI.build(id));
        ObjectNode expectedResponseJson = requestJson.deepCopy()
            .putNull("timesReviewed")
            .putNull("reviewDueDate");
        assertResponseBodyIs(response, expectedResponseJson);
    }

    @Test
    void testReviewQuestionTodayThatFieldsGetUpdatedCorrectly() {
        UriComponentsBuilder reviewURI = UriComponentsBuilder.fromUri(uri).path("/{id}/reviewToday");
        int id = 4;
        ObjectNode requestJson = new ObjectMapper().createObjectNode()
            .put("id", id)
            .put("url", "dfsd");
        sendHttpRequest("POST", uri, requestJson);

        ObjectNode updateTimesReviewed = new ObjectMapper().createObjectNode()
            .put("timesReviewed", 5);
        sendHttpRequest("PATCH", reviewURI.build(id), updateTimesReviewed);

        UriComponentsBuilder getURI = UriComponentsBuilder.fromUri(uri).path("/{id}");
        HttpResponse<String> response = sendHttpRequest("GET", getURI.build(id));
        ObjectNode expectedResponseJson = requestJson.deepCopy()
            .put("timesReviewed", 5)
            .put("reviewDueDate", LocalDate.now().plusDays(30).toString());
        assertResponseBodyIs(response, expectedResponseJson);
    }

    @Test
    void testOldestDueQuestionThatTheOldestDueQuestionIsReturned() {
        ObjectNode oldest = new ObjectMapper().createObjectNode()
            .put("id", 3)
            .put("reviewDueDate", LocalDate.now().plusDays(-30).toString());
        sendHttpRequest("POST", uri, oldest);

        ObjectNode older = new ObjectMapper().createObjectNode()
            .put("id", 4)
            .put("reviewDueDate", LocalDate.now().plusDays(-10).toString());
        sendHttpRequest("POST", uri, older);

        UriComponentsBuilder oldestDueURI = UriComponentsBuilder.fromUri(uri).path("/oldestDue");
        ObjectNode expectedResponseJson = oldest.deepCopy()
            .putNull("url")
            .putNull("timesReviewed");
        HttpResponse<String> response = sendHttpRequest("GET", oldestDueURI.build().toUri());
        assertResponseBodyIs(response, expectedResponseJson);
    }
}
