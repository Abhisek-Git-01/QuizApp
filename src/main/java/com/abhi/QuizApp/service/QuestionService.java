package com.abhi.QuizApp.service;

import com.abhi.QuizApp.entity.Question;
import com.abhi.QuizApp.repository.QuestionRepository;
import com.abhi.QuizApp.repository.QuizRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.dao.DataAccessException;

import java.util.List;
import java.util.Optional;

@Service
public class QuestionService {

    @Autowired
    private QuestionRepository questionRepository;


    // Get all questions
    public List<Question> getAllQuestions() {
        return questionRepository.findAll();
    }

    // Get questions by category
    public List<Question> getQuestionByCategory(String category) {
        return questionRepository.findByCategory(category);
    }

    // Add a single question
    public Question addQuestion(Question question) {
        try {
            return questionRepository.save(question);
        } catch (DataAccessException e) {
            throw new RuntimeException("Database error while saving question", e);
        }
    }

    // Add multiple questions
    public List<Question> addAllQuestions(List<Question> questions) {
        try {
            return questionRepository.saveAll(questions);
        } catch (DataAccessException e) {
            throw new RuntimeException("Database error while saving questions", e);
        }
    }

    // Remove a question by ID
    public void removeQuestion(int qId) {
        if (!questionRepository.existsById(qId)) {
            throw new RuntimeException("Question not found with id " + qId);
        }
        questionRepository.deleteById(qId);
    }

    // Get question by ID
    public Question getQuestionById(int qId) {
        return questionRepository.findById(qId)
                .orElseThrow(() -> new RuntimeException("Question not found with id " + qId));
    }
}
