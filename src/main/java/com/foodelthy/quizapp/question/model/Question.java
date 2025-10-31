package com.foodelthy.quizapp.question.model;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@Data
public class Question {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String question;

    private int difficultyLevel = 1;

    private String category = "General Knowledge";

    @OneToMany(cascade = CascadeType.ALL, mappedBy = "question", orphanRemoval = true)
    @JsonManagedReference
    private List<Answer> answers = new ArrayList<>();

    public Question(Long id) {
        this.id = id;
    }
}
