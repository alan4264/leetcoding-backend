package com.alan.leetcoding.database;

import com.alan.leetcoding.question.Question;
import com.alan.leetcoding.question.QuestionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;
import java.time.LocalDate;


@Component
@Profile("development")
public class DevelopmentInitialize implements CommandLineRunner {

    @Autowired
    private QuestionRepository questionRepository;

    @Override
    public void run(String... args) throws Exception {
        questionRepository.save(new Question(5, "http://www.abc.com", 5, LocalDate.now()));
        questionRepository.save(new Question(10, "http://www.google.ca", 2, LocalDate.now().minusDays(1)));
    }
}
