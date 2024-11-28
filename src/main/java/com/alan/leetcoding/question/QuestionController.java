package com.alan.leetcoding.question;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Optional;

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
    public ResponseEntity reviewQuestionToday(@PathVariable int id, @RequestBody Question question) {
        boolean isSuccess = questionService.reviewQuestionToday(id, question.getTimesReviewed());
        if (isSuccess) {
            return ResponseEntity.status(200).build();
        } else {
            return ResponseEntity.status(404).build();
        }
    }

    @GetMapping("/oldestDue")
    public ResponseEntity getOldestDueQuestion() {
        Optional<Question> oldestDue = questionService.getOldestDueQuestion();
        if (oldestDue.isPresent()) {
            return ResponseEntity.of(oldestDue);
        } else {
            return ResponseEntity.noContent().build();
        }
    }
}
