package com.foodelthy.quizapp.quiz.service;

import com.foodelthy.quizapp.question.model.Answer;
import com.foodelthy.quizapp.question.model.Question;
import com.foodelthy.quizapp.question.model.dto.AnswerWrapper;
import com.foodelthy.quizapp.question.model.dto.QuestionWrapper;
import com.foodelthy.quizapp.question.repository.QuestionRepository;
import com.foodelthy.quizapp.quiz.model.Quiz;
import com.foodelthy.quizapp.quiz.model.dto.QuizResponse;
import com.foodelthy.quizapp.quiz.model.dto.QuizWrapper;
import com.foodelthy.quizapp.quiz.repository.QuizRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class QuizService {
    @Autowired
    QuizRepository quizRepository;
    @Autowired
    private QuestionRepository questionRepository;


    public ResponseEntity<Quiz> createQuiz(String category, int numberOfQuestions, String quizTitle) {
        List<Question> questions = questionRepository.findRandomQuestionByCategory(category, numberOfQuestions);

        Quiz quiz = new Quiz();
        quiz.setTitle(quizTitle);
        quiz.setQuestion(questions);

        quizRepository.save(quiz);

        return new ResponseEntity<>(HttpStatus.CREATED);
    }

    public ResponseEntity<List<QuizWrapper>> getQuiz(Long id) {
        Optional<Quiz> quiz = quizRepository.findById(id);

        if (quiz.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        List<Question> questionFromDB = quiz.get().getQuestion() != null ? quiz.get().getQuestion() : Collections.emptyList();
        List<QuestionWrapper> questionsForUser = new ArrayList<>();

        for (Question question : questionFromDB) {
            List<Answer> answersFromDB = question.getAnswers() != null ? question.getAnswers() : Collections.emptyList();
            List<AnswerWrapper> answerForUser = new ArrayList<>();

            for (Answer answer : answersFromDB) {
                answerForUser.add(new AnswerWrapper(answer.getId(), answer.getAnswer()));
            }

            questionsForUser.add(new QuestionWrapper(
                    question.getId(),
                    question.getQuestion(),
                    question.getCategory(),
                    answerForUser)
            );
        }

        QuizWrapper quizForUser = new QuizWrapper(quiz.get().getId(), quiz.get().getTitle(), questionsForUser);

        return ResponseEntity.ok(List.of(quizForUser));
    }

    public ResponseEntity<Integer> getQuizQuestionsWithCorrectAnswer(Long id, List<QuizResponse> userQuizResponses) {
        Optional<Quiz> quizOption = quizRepository.findById(id);
        if (quizOption.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        Quiz quiz = quizOption.get();
        List<Question> questionFromDB = quiz.getQuestion() != null ? quiz.getQuestion() : Collections.emptyList();

        Map<Long, Long> correctQuestionAndAnswerByQuiz = new HashMap<>();
        for (Question question : questionFromDB) {
            List<Answer> answersFromDB = question.getAnswers() != null ? question.getAnswers() : Collections.emptyList();
            for (Answer answer : answersFromDB) {
                if (answer.isCorrect()) {
                    correctQuestionAndAnswerByQuiz.put(question.getId(), answer.getId());
                    break;
                }
            }
        }

        Integer correctAnswerCount = 0;
        if (userQuizResponses != null) {
            for (QuizResponse userQuizResponse : userQuizResponses) {
                Long correctAnswerId = correctQuestionAndAnswerByQuiz.get(userQuizResponse.getQuestion_id());
                if (correctAnswerId != null && correctAnswerId.equals(userQuizResponse.getAnswer_id())) {
                    correctAnswerCount++;
                }
            }
        }

        return new ResponseEntity<>(correctAnswerCount, HttpStatus.OK);
    }
}
