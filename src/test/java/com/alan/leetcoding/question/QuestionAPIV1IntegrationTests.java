package com.alan.leetcoding.question;

import static com.alan.tools.Http.sendHttpRequest;
import static com.alan.tools.StaticMethods.traceIfException;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import io.github.cdimascio.dotenv.Dotenv;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import java.net.URI;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.springframework.web.util.UriComponentsBuilder;
import org.springframework.core.env.Environment;


@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class QuestionAPIV1IntegrationTests {

    @LocalServerPort
    private int port;
    @Autowired
    private QuestionRepository questionRepository;
    @Autowired
    private QuestionService questionService;
    private URI uri;
    @Autowired
    private Environment environment;

    @DynamicPropertySource
    static void dynamicProperties(DynamicPropertyRegistry registry) {
        String profile = "development";
        Dotenv.configure()
            .directory("D:/Projects/leetcoding/backend")
            .filename(".env." + profile)
            .systemProperties().load();
    }

    @BeforeEach
    void clearDatabase() {
        questionRepository.deleteAll();
        uri = traceIfException(() -> new URI("http", null, "localhost", port, "/api/v1/questions", null, null));
    }

    @Test
    void testJsonFormatOfControllersOutput() {
        // Create a question in the database.
        int id = 4;
        String url = "dfsd";
        int timesReviewed = 3;
        LocalDate reviewDueDate = LocalDate.now();
        questionRepository.save(new Question(id, url, timesReviewed, reviewDueDate));

        // Retrieve its Json representation from the server.
        UriComponentsBuilder oldestDueURI = UriComponentsBuilder.fromUri(uri).path("/oldestDue");
        JsonNode responseJson = sendHttpRequest("GET", oldestDueURI.build(id));

        // Spring Boot's Json representation of Dates is like this.
        List<Integer> numbers = new ArrayList<>();
        numbers.add(reviewDueDate.getYear());
        numbers.add(reviewDueDate.getMonthValue());
        numbers.add(reviewDueDate.getDayOfMonth());
        ArrayNode expectedDate = new ObjectMapper().valueToTree(numbers);

        // Confirm the entire Json is as expected.
        ObjectNode expectedJson = new ObjectMapper().createObjectNode()
            .put("id", id)
            .put("url", url)
            .put("timesReviewed", timesReviewed)
            .set("reviewDueDate", expectedDate);
        assertEquals(responseJson, expectedJson);
    }

    @Test
    void testCreateId() {
        // Confirm a row with only an id is created in the database.
        int id = 6;
        questionService.createId(id);
        Question question = questionRepository.findById(id).get();
        assertEquals(question.getId(), id);
        assertNull(question.getUrl());
        assertNull(question.getTimesReviewed());
        assertNull(question.getReviewDueDate());
    }

//    @Test
//    void testGetQuestionThatResultMatchesDataInDatabase() {
//        UriComponentsBuilder getURI = UriComponentsBuilder.fromUri(uri).path("/{id}");
//        int id = 4;
//        ObjectNode requestJson = new ObjectMapper().createObjectNode()
//            .put("id", id)
//            .put("url", "dfsd");
//        sendHttpRequest("POST", uri, requestJson);
//
//        JsonNode responseJson = sendHttpRequest("GET", getURI.build(id));
//        ObjectNode expectedJson = requestJson.deepCopy()
//            .putNull("timesReviewed")
//            .putNull("reviewDueDate");
//        assertEquals(responseJson, expectedJson);
//    }

    @Test
    void testReviewToday() {
        // Create a question.
        int id = 4;
        questionRepository.save(new Question(id, "dfsd", null, null));

        // Use the /reviewToday endpoint to update it.
        UriComponentsBuilder reviewURI = UriComponentsBuilder.fromUri(uri).path("/{id}/reviewToday");
        ObjectNode body = new ObjectMapper().createObjectNode()
            .put("timesReviewed", 5);
        sendHttpRequest("PATCH", reviewURI.build(id), body);

        // Its timesReviewed and reviewDueDate fields should be updated.
        Question question = questionRepository.findById(id).get();
        assertEquals(question.getTimesReviewed(), 5);
        assertEquals(question.getReviewDueDate(), LocalDate.now().plusDays(30));
    }

    @Test
    void testOldestDue() {
        // Create the oldest question.
        int oldestId = 3;
        LocalDate oldestReviewDueDate = LocalDate.now().plusDays(-30);
        questionRepository.save(new Question(oldestId, null, null, oldestReviewDueDate));

        // Create another question newer than the oldest.
        LocalDate newerReviewDueDate = LocalDate.now().plusDays(-10);
        questionRepository.save(new Question(4, null, null, newerReviewDueDate));

        // Confirm the oldest question is returned.
        UriComponentsBuilder oldestDueURI = UriComponentsBuilder.fromUri(uri).path("/oldestDue");
        JsonNode responseJson = sendHttpRequest("GET", oldestDueURI.build().toUri());
        assertEquals(responseJson.get("id").asInt(), oldestId);
    }
}
