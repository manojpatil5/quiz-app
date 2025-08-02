package com.quiz.app.quiz_app.controller;

import com.quiz.app.quiz_app.model.Question;
import com.quiz.app.quiz_app.model.Quiz;
import com.quiz.app.quiz_app.service.QuizService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/quizzes")
public class QuizController {

    @Autowired
    private QuizService quizService;

    @GetMapping
    public List<Quiz> getAll() {
        return quizService.getAllQuizzes();
    }

    @GetMapping("/{id}")
    public Quiz get(@PathVariable Long id) {
        return quizService.getQuiz(id);
    }

    @PostMapping
    public Quiz create(@RequestBody Quiz quiz) {
        return quizService.createQuiz(quiz);
    }


}
