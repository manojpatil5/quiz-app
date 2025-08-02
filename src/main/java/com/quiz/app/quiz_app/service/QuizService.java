package com.quiz.app.quiz_app.service;

import com.quiz.app.quiz_app.model.Question;
import com.quiz.app.quiz_app.model.Quiz;
import com.quiz.app.quiz_app.repository.QuestionRepository;
import com.quiz.app.quiz_app.repository.QuizRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QuizService {

    @Autowired
    private QuizRepository quizRepository;

    @Autowired
    private QuestionRepository questionRepository;

    public List<Quiz> getAllQuizzes(){
        return quizRepository.findAll();
    }

    public Quiz getQuiz(Long id) {
        return quizRepository.findById(id).orElseThrow();
    }

    public Quiz createQuiz(Quiz quiz){
        return  quizRepository.save(quiz);
    }


}
