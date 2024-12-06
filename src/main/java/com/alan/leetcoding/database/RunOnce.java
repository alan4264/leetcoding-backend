package com.alan.leetcoding.database;

import com.alan.leetcoding.question.Question;
import com.alan.leetcoding.question.QuestionRepository;
import com.alan.leetcoding.question.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;
import java.time.LocalDate;


@Component
@Profile("development")
public class RunOnce implements CommandLineRunner {

    @Autowired
    private QuestionRepository questionRepository;

    @Autowired
    private QuestionService questionService;

    @Override
    public void run(String... args) throws Exception {

    }
}
