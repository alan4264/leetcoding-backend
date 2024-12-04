package com.alan.leetcoding.question;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Optional;


@Service
public class QuestionService {

    @Autowired
    private QuestionRepository questionRepository;

    public boolean createId(int id) {
        return questionRepository.createQuestionUsingId(id) == 1;
    }

    public boolean updateUrl(int id, String url) {
        return questionRepository.updateUrl(id, url) == 1;
    }

    public boolean reviewToday(int id, int timesReviewed) {
        return questionRepository.reviewQuestionToday(id, timesReviewed) == 1;
    }

    public Optional<Question> oldestDue() {
        return questionRepository.findOldestDueQuestion();
    }
}
