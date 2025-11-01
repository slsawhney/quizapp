package com.foodelthy.quizapp.quiz.controller;

import com.foodelthy.quizapp.quiz.model.Quiz;
import com.foodelthy.quizapp.quiz.model.dto.QuizResponse;
import com.foodelthy.quizapp.quiz.model.dto.QuizWrapper;
import com.foodelthy.quizapp.quiz.service.QuizService;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/quiz")
@Data
public class QuizControllerV1 {

    @Autowired
    QuizService quizService;

    @GetMapping("create")
    public ResponseEntity<Quiz> createQuiz(
            @RequestParam String category,
            @RequestParam int numberOfQuestions,
            @RequestParam String quizTitle) {

        return quizService.createQuiz(category, numberOfQuestions, quizTitle);
    }

    @GetMapping("{id}")
    public ResponseEntity<List<QuizWrapper>> getQuiz(@PathVariable Long id) {
        return quizService.getQuiz(id);
    }

    @PostMapping("submit/{id}")
    public ResponseEntity<Integer> submitQuiz(@PathVariable Long id, @RequestBody List<QuizResponse> quizResponses) {

        return quizService.getQuizQuestionsWithCorrectAnswer(id, quizResponses);
    }
}
