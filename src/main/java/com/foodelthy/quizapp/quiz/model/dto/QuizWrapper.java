package com.foodelthy.quizapp.quiz.model.dto;

import com.foodelthy.quizapp.question.model.Answer;
import com.foodelthy.quizapp.question.model.dto.QuestionWrapper;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class QuizWrapper {

    private Long id;

    private String title;

    private List<QuestionWrapper> questions;
}
