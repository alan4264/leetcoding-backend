package com.alan.leetcoding.question;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Optional;


@Service
public class QuestionService {

    @Autowired
    private QuestionRepository questionRepository;

    public int duesCount() {
        return questionRepository.duesCount();
    }

    public Optional<Question> dueQuestionToReivewFirst() {
        return questionRepository.dueQuestionToReivewFirst();
    }

    public boolean reviewToday(int id, int timesReviewed) {
        timesReviewed = Math.max(timesReviewed, 1);
        timesReviewed = Math.min(timesReviewed, 6);
        return questionRepository.reviewToday(id, timesReviewed) == 1;
    }

    public void updateUrl(int id, String url) {
        questionRepository.updateUrl(id, url);
    }
}
