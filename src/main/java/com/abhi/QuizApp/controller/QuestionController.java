package com.abhi.QuizApp.controller;

import com.abhi.QuizApp.entity.Question;
import com.abhi.QuizApp.service.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/question")
public class QuestionController {

    @Autowired
    private QuestionService questionService;

    @GetMapping("/allQuestions")
    public ResponseEntity<List<Question>>getAllQuestion(){

        List<Question> questionList = questionService.getAllQuestions();
        return new ResponseEntity<>(questionList,HttpStatus.OK);
    }
    @GetMapping("/category/{category}")
    public ResponseEntity<List<Question>> getQuestionsByCategory(@PathVariable String category){
        List<Question> questionList = questionService.getQuestionByCategory(category);
        return new ResponseEntity<>(questionList, HttpStatus.OK);
    }
    @PostMapping("/add")
    public ResponseEntity<String> addQuestion(@RequestBody Question question){
        questionService.addQuestion(question);
        return new ResponseEntity<>("success",HttpStatus.CREATED);
    }
    @PostMapping("/addAll")
    public ResponseEntity<String> addAllQuestion(@RequestBody List<Question> questions){
            questionService.addAllQuestions(questions);
            return new ResponseEntity<>("success",HttpStatus.OK);
    }
    @DeleteMapping("/delete/{qId}")
    public ResponseEntity<String> removeQuestion(@PathVariable int qId){
        questionService.removeQuestion(qId);
        return new ResponseEntity<>("success",HttpStatus.OK);
    }
}
