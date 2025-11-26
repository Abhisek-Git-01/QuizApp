package com.abhi.QuizApp.controller;

import com.abhi.QuizApp.entity.Question;
import com.abhi.QuizApp.entity.QuestionWrapper;
import com.abhi.QuizApp.entity.Response;
import com.abhi.QuizApp.service.QuizService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("quiz")
public class QuizController {

    @Autowired
    private QuizService quizService;

    @PostMapping("/create")
    public ResponseEntity  createQuiz(@RequestParam String category, @RequestParam int numQ, @RequestParam String title) throws Exception {
        quizService.createQuiz(category,numQ,title);
        return new ResponseEntity<>("success", HttpStatus.CREATED);
    }
    @GetMapping("/get/{id}")
    public ResponseEntity<List<Question>> getQuiz(@PathVariable int id) throws Exception {
        List<QuestionWrapper> questionList = quizService.getQuiz(id);

        return new ResponseEntity(questionList,HttpStatus.OK);
    }
    @PostMapping("/submit/{id}")
    public ResponseEntity<Integer> submitQuiz(@PathVariable int id, @RequestBody List<Response> responses){

        return new ResponseEntity<>( quizService.calculateResult(id,responses),HttpStatus.OK);
    }

}
