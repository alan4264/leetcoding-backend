package com.alan.leetcoding.question;

import static com.alan.tools.Http.sendHttpRequest;
import static com.alan.tools.StaticMethods.traceIfException;
import static org.junit.jupiter.api.Assertions.assertEquals;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import io.github.cdimascio.dotenv.Dotenv;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import java.net.URI;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.springframework.web.util.UriComponentsBuilder;
import java.util.concurrent.ThreadLocalRandom;


@ActiveProfiles("testing")
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class QuestionAPIV1IntegrationTests {

    @LocalServerPort
    private int port;

    @Autowired
    private QuestionRepository questionRepository;

    @Autowired
    private QuestionService questionService;

    private URI uri;
    private URI dueQuestionToReviewFirstUri;

    @DynamicPropertySource
    static void dynamicProperties(DynamicPropertyRegistry registry) {
        Dotenv.configure()
            .directory("D:/Projects/leetcoding/backend")
            .filename(".env")
            .systemProperties().load();
    }

    @BeforeAll
    void setUri() {
        uri = traceIfException(() -> new URI("http", null, "localhost", port, "/api/v1/questions", null, null));
        dueQuestionToReviewFirstUri = UriComponentsBuilder.fromUri(uri).path("/dueQuestionToReviewFirst")
            .build().toUri();
    }

    @BeforeEach
    void clearDatabase() {
        questionRepository.deleteAll();
    }

    @Test
    void testJsonFormatOfControllersOutput() {
        // Create a question in the database.
        int id = ThreadLocalRandom.current().nextInt(1, 100);
        String url = "dfsd";
        int timesReviewed = 3;
        LocalDate reviewDueDate = LocalDate.now();
        questionRepository.save(new Question(id, url, timesReviewed, reviewDueDate));

        // Retrieve its Json representation from the server.
        JsonNode responseJson = sendHttpRequest("GET", dueQuestionToReviewFirstUri);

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
    void testDuesCount() {
        // Create 3 due questions. 1 non-due question.
        questionRepository.save(new Question(1, null, null, LocalDate.now().plusDays(-10)));
        questionRepository.save(new Question(2, null, null, LocalDate.now().plusDays(10)));
        questionRepository.save(new Question(3, null, null, LocalDate.now().plusDays(-50)));
        questionRepository.save(new Question(4, null, null, LocalDate.now().plusDays(-30)));

        // Confirm only the due questions are counted.
        UriComponentsBuilder duesCountUri = UriComponentsBuilder.fromUri(uri).path("/duesCount");
        JsonNode responseJson = sendHttpRequest("GET", duesCountUri.build().toUri());
        assertEquals(responseJson.asInt(), 3);
    }


    @Test
    void testDueQuestionToReviewFirst() {
        // Create an older due question.
        int olderId = ThreadLocalRandom.current().nextInt(1, 100);
        LocalDate olderDueDate = LocalDate.now().plusDays(-30);
        questionRepository.save(new Question(olderId, null, null, olderDueDate));

        // Create a newer due question.
        LocalDate newerReviewDueDate = LocalDate.now().plusDays(-10);
        int newerId = ThreadLocalRandom.current().nextInt(100, 200);
        questionRepository.save(new Question(newerId, null, null, newerReviewDueDate));

        // Confirm the newer due question is returned from the endpoint.
        JsonNode responseJson = sendHttpRequest("GET", dueQuestionToReviewFirstUri);
        assertEquals(responseJson.get("id").asInt(), newerId);
    }

    @Test
    void testReviewToday() {
        // Create a question.
        int id = ThreadLocalRandom.current().nextInt(1, 100);
        questionRepository.save(new Question(id, "dfsd", null, null));

        // Use the /reviewToday endpoint to update it.
        UriComponentsBuilder reviewURI = UriComponentsBuilder.fromUri(uri).path("/{id}/reviewToday");
        ObjectNode body = new ObjectMapper().createObjectNode()
            .put("timesReviewed", 5);
        sendHttpRequest("PATCH", reviewURI.build(id), body);

        // Confirm its timesReviewed and reviewDueDate fields are updated.
        Question question = questionRepository.findById(id).get();
        assertEquals(question.getTimesReviewed(), 5);
        assertEquals(question.getReviewDueDate(), LocalDate.now().plusDays(30));
    }

    @Test
    void testUpdateUrlWithNewQuestion() {
        // Confirm a new row is created, containing id and url.
        int id = ThreadLocalRandom.current().nextInt(1, 100);
        String url = "emovme";
        questionService.updateUrl(id, url);
        Question question = questionRepository.findById(id).get();
        assertEquals(question.getUrl(), url);
    }

    @Test
    void testUpdateUrlOfExistingQuestion() {
        // Confirm only the url field is updated, other fields unchanged.
        int id = ThreadLocalRandom.current().nextInt(1, 100);
        Question before = questionRepository.save(new Question(id, "deo", 3, LocalDate.now()));
        String url = "emovme";
        questionService.updateUrl(id, url);
        Question after = questionRepository.findById(id).get();
        assertEquals(after.getUrl(), url);
        assertEquals(after.getTimesReviewed(), before.getTimesReviewed());
        assertEquals(after.getReviewDueDate(), before.getReviewDueDate());
    }
}
