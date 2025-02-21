package com.alan.leetcoding.question;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;
import java.util.Optional;


public interface QuestionRepository extends JpaRepository<Question, Integer>{
    @Query(value =  """
                    SELECT COUNT(*)
                    FROM question
                    WHERE review_due_date <= CURRENT_DATE();
                    """,
        nativeQuery = true)
    int duesCount();

    @Query(value =  """
                    SELECT *
                    FROM question
                    WHERE review_due_date <= CURRENT_DATE()
                    ORDER BY review_due_date DESC
                    LIMIT 1;
                    """,
        nativeQuery = true)
    Optional<Question> dueQuestionToReivewFirst();

    @Query(value =  """
                    WITH WaitDays AS (
                        SELECT wait_days as result
                        FROM review_interval
                        WHERE times_reviewed = :timesReviewed
                        LIMIT 1
                    )
                    UPDATE question
                    SET times_reviewed = :timesReviewed,
                        review_due_date = CURRENT_DATE() + INTERVAL (SELECT result FROM WaitDays) DAY
                    WHERE id = :id;
                    """,
        nativeQuery = true)
    @Modifying
    @Transactional
    int reviewToday(@Param("id") int id, @Param("timesReviewed") int timesReviewed);

    @Query(value =  """
                    INSERT INTO question (id, url)
                    VALUES (:id, :url)
                    ON DUPLICATE KEY UPDATE
                        url = VALUES(url);
                    """,
        nativeQuery = true)
    @Modifying
    @Transactional
    int updateUrl(@Param("id") int id, @Param("url") String url);
}
