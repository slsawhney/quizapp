package com.foodelthy.quizapp.question.controller;

import com.foodelthy.quizapp.question.model.Question;
import com.foodelthy.quizapp.question.service.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1")
public class QuestionControllerV1 {

    @Autowired
    QuestionService questionService = new QuestionService();

    @GetMapping("questions")
    public ResponseEntity<List<Question>> getQuestions() {
        return questionService.getQuestions();
    }

    @GetMapping("question/{id}")
    public ResponseEntity<Question> getQuestion(@PathVariable Long id) {
        return questionService.getQuestion(id);
    }

    @GetMapping("questions/category/{category}")
    public ResponseEntity<List<Question>> getQuestionsByCategory(@PathVariable String category) {
        return questionService.getQuestionsByCategory(category);
    }

    @PutMapping("question")
    public ResponseEntity<Question> updateQuestion(@RequestBody Question question) {
        return questionService.UpdateQuestion(question);
    }

    @PostMapping("question")
    public ResponseEntity<Question> addQuestion(@RequestBody Question question) {
        return questionService.addQuestion(question);
    }

    @DeleteMapping("question/{id}")
    public ResponseEntity<Question> deleteQuestion(@PathVariable Long id) {
        return questionService.deleteQuestion(id);
    }
}
