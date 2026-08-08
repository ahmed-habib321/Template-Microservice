package org.example.quizservice.dto;

import lombok.Value;

import java.io.Serializable;

public record QuestionDto(
        Integer id,
        String questionTitle,
        String option1,
        String option2,
        String option3,
        String option4
) {
}