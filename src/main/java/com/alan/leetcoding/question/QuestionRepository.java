package com.alan.leetcoding.question;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface QuestionRepository extends JpaRepository<Question, Integer>{
    @Query(value =  """
                    SELECT *
                    FROM question
                    WHERE review_due_date >= CURRENT_DATE()
                    ORDER BY review_due_date DESC;
                    """,
        nativeQuery = true)
    List<Question> findAllDueQuestions();

}
