package com.karthi.quiz11.dto;

public record QuestionDto(
        Long id,
        String questionTitle,
        String option1,
        String option2,
        String option3,
        String option4
) {
}
