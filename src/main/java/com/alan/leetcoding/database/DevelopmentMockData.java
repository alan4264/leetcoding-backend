package com.alan.leetcoding.database;

import com.alan.leetcoding.question.Question;
import com.alan.leetcoding.question.QuestionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import java.time.LocalDate;
import org.springframework.stereotype.Component;


@Component
@Profile("development")
public class DevelopmentMockData implements CommandLineRunner {

    @Autowired
    private QuestionRepository questionRepository;

    @Override
    public void run(String... args) throws Exception {
        for (int id = 1; id <= 3; id++) {
            Question question = questionRepository.findById(id).get();
            question.setReviewDueDate(LocalDate.now().minusDays(id));
            questionRepository.save(question);
        }
    }
}
