package com.karthi.quiz11.controller;


import com.karthi.quiz11.dto.QuestionDto;
import com.karthi.quiz11.dto.SubmitDto;
import com.karthi.quiz11.entity.Quiz;
import com.karthi.quiz11.service.QuizService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/quiz")
@RequiredArgsConstructor
public class QuizController {

    final private QuizService quizService;

    @GetMapping("/create")
    public ResponseEntity<Quiz> createQuiz(
            @RequestParam String category,
            @RequestParam Integer noOfQuestions,
            @RequestParam String quizTitle
    ){
        return new ResponseEntity<>(quizService.createQuiz(category, noOfQuestions, quizTitle), HttpStatus.CREATED) ;
    }

    @GetMapping("/id/{id}")
    public ResponseEntity<List<QuestionDto>> getQuizById(@PathVariable Integer id){
        return new ResponseEntity<>(quizService.findQuizById(id),HttpStatus.OK);
    }

    @PostMapping("/submit/{id}")
    public ResponseEntity<Integer> submitQuiz(@PathVariable Integer id, @RequestBody List<SubmitDto> submitDto ){
        return new ResponseEntity<>(quizService.calculateScore(id,submitDto),HttpStatus.OK);
    }

}
