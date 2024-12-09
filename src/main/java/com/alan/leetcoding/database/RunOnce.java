package com.alan.leetcoding.database;

import com.alan.leetcoding.question.QuestionRepository;
import com.alan.leetcoding.question.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;


@Component
@Profile("none")
public class RunOnce implements CommandLineRunner {

    @Autowired
    private QuestionRepository questionRepository;

    @Autowired
    private QuestionService questionService;

    @Autowired
    private ImportAllProblems task;

    @Override
    public void run(String... args) throws Exception {
        System.out.println("RunOnce started...");
        task.importAllProblems();
        System.out.println("RunOnce finished.");
    }
}
