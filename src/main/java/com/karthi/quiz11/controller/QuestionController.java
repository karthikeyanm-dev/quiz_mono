package com.karthi.quiz11.controller;

import com.karthi.quiz11.entity.Question;
import com.karthi.quiz11.service.QuestionService;
import lombok.Getter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;

@RestController
@RequestMapping("/api/question")
public class QuestionController {
    @Autowired
    private QuestionService questionService;

    @GetMapping("/all-questions")
    public ResponseEntity<?> getAllQuestions() {
        return new ResponseEntity<>(questionService.getAllQuestions(), HttpStatus.OK);
    }

    @GetMapping("/category/{category}")
    public ResponseEntity<?> getAllQuestionsByCategory(@PathVariable String category) {
        List<Question> questions = questionService.getAllQuestionsByCategory(category);
        if (questions.isEmpty()) {
            HashMap<String, Object> response = new HashMap<>();
            response.put("message", "No questions found for given category " + category);
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(questions,HttpStatus.OK);
    }

    @PostMapping("/add-question")
    public ResponseEntity<?> addQuestion(@RequestBody Question question) {
        return new ResponseEntity<>(questionService.saveQuestion(question),HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getQuestionById(@PathVariable Integer id) {
        return new ResponseEntity<>(questionService.findQuestionById(id),HttpStatus.OK);
    }





}
