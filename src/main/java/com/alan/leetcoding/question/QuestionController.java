package com.alan.leetcoding.question;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import java.util.Optional;


@RestController
@RequestMapping("api/v1/questions")
public class QuestionController{

    @Autowired
    private QuestionService questionService;

    @GetMapping("/duesCount")
    public ResponseEntity duesCount() {
        return ResponseEntity.ok(questionService.duesCount());
    }

    @GetMapping("/dueQuestionToReviewFirst")
    public ResponseEntity dueQuestionToReivewFirst() {
        Optional<Question> dueQuestion = questionService.dueQuestionToReivewFirst();
        if (dueQuestion.isPresent()) {
            return ResponseEntity.of(dueQuestion);
        } else {
            return ResponseEntity.noContent().build();
        }
    }

    @PatchMapping("/{id}/reviewToday")
    public ResponseEntity reviewToday(@PathVariable int id, @RequestBody Question question) {
        boolean isSuccess = questionService.reviewToday(id, question.getTimesReviewed());
        if (isSuccess) {
            return ResponseEntity.status(200).build();
        } else {
            return ResponseEntity.status(404).build();
        }
    }
}
