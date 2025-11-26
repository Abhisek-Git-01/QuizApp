package com.abhi.QuizApp.service;

import com.abhi.QuizApp.entity.Question;
import com.abhi.QuizApp.entity.QuestionWrapper;
import com.abhi.QuizApp.entity.Quiz;
import com.abhi.QuizApp.entity.Response;
import com.abhi.QuizApp.repository.QuestionRepository;
import com.abhi.QuizApp.repository.QuizRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class QuizService {

    @Autowired
    private QuizRepository quizRepository;

    @Autowired
    private QuestionRepository questionRepository;

    public void createQuiz(String category, int numQ, String title) throws Exception {

        List<Question> questions = questionRepository.findByRandomCategory(category,numQ);
       if(questions.isEmpty()){
           throw new Exception("Questions not found");
       }
       else {
           Quiz quiz = new Quiz();
           quiz.setTitle(title);
           quiz.setQuestions(questions);
           quizRepository.save(quiz);

       }
    }

    public List<QuestionWrapper>getQuiz(int id) {
        Optional<Quiz> quiz = quizRepository.findById(id);
        List<Question> questions = quiz.get().getQuestions();
        List<QuestionWrapper> questionsForUser = new ArrayList<>();

        for (Question q : questions) {
            QuestionWrapper qw = new QuestionWrapper(q.getId(), q.getQuestionTitle(), q.getOption1(), q.getOption2(), q.getOption3(), q.getOption4());
            questionsForUser.add(qw);
        }
        return questionsForUser;
    }

    public Integer calculateResult(int id, List<Response> responses) {
        Quiz quiz = quizRepository.findById(id).get();
        List<Question> questions = quiz.getQuestions();
        int right = 0;
        int i = 0;
        for(Response r : responses){
            if(r.getAnswer().equals(questions.get(i).getRightAnswer())){
                right++;
            }
            i++;
        }
        return right;
    }
}


