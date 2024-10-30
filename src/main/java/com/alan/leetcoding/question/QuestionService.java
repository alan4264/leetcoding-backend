package com.alan.leetcoding.question;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class QuestionService {

    @Autowired
    private QuestionRepository questionRepository;

    public Question createQuestion(Question question) {
        return questionRepository.save(question);
    }

    public Optional<Question> getQuestion(int id) {
        return questionRepository.findById(id);
    }

    public boolean reviewQuestionToday(int id, int timesReviewed) {
        return questionRepository.reviewQuestionToday(id, timesReviewed) == 1;
    }

    public Optional<Question> getOldestDueQuestion() {
        return questionRepository.findOldestDueQuestion();
    }
}
