package com.foodelthy.quizapp.question.model.dto;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.foodelthy.quizapp.question.model.Answer;
import jakarta.persistence.CascadeType;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class QuestionWrapper {
    private Long id;

    private String question;

    private String category;

    private List<AnswerWrapper> answers;
}
