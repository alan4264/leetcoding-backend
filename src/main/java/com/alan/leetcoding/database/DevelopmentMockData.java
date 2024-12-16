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
        Question question = questionRepository.findById(2000).get();
        question.setReviewDueDate(LocalDate.now().minusDays(1));
        questionRepository.save(question);

        Question question2 = questionRepository.findById(738).get();
        question2.setReviewDueDate(LocalDate.now().minusDays(1));
        questionRepository.save(question2);

        Question question3 = questionRepository.findById(12).get();
        question3.setReviewDueDate(LocalDate.now().minusDays(1));
        questionRepository.save(question3);
    }
}
