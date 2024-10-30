package com.alan.leetcoding.question;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/v1/questions")
public class QuestionController{
    private QuestionService questionService;

    @Autowired
    public QuestionController(QuestionService questionService) {
        this.questionService = questionService;
    }

    @GetMapping("/{id}")
    public Question getQuestion(@PathVariable int id) {
        return questionService.getQuestion(id).get();
    }

    @PostMapping
    public Question createQuestion(@RequestBody Question question) {
        return questionService.createQuestion(question);
    }

    @PatchMapping("/{id}/reviewToday")
    public boolean reviewQuestionToday(@PathVariable int id, @RequestBody Question question) {
        return questionService.reviewQuestionToday(id, question.getTimesReviewed());
    }
}
