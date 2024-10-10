package com.alan.leetcoding.question;

import jakarta.persistence.Entity;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import jakarta.persistence.Id;
import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Question {
    @Id
    private int id;
    private String url;
    private Integer timesReviewed;
    private LocalDate reviewDueDate;
}
