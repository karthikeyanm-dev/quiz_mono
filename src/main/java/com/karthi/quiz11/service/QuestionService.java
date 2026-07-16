package com.karthi.quiz11.service;

import com.karthi.quiz11.dto.QuestionDto;
import com.karthi.quiz11.entity.Question;
import com.karthi.quiz11.repository.QuestionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QuestionService {
    @Autowired
    private QuestionRepository questionRepository;

    public List<Question> getAllQuestions() {
        return questionRepository.findAll();
    }

    public List<Question> getAllQuestionsByCategory(String category) {
        return questionRepository.findByCategoryIgnoreCase(category);
    }


    public Object saveQuestion(Question question) {
        return questionRepository.save(question);
    }

    public QuestionDto findQuestionById(Integer id) {
        Question question = questionRepository.findById(id).orElseThrow(
                () -> new RuntimeException("Question Not Found for the given id : " + id)
        );
        QuestionDto questionDto = new QuestionDto(
                question.getId(),
                question.getQuestionTitle(),
                question.getOption1(),
                question.getOption2(),
                question.getOption3(),
                question.getOption4()
        );
        return questionDto;
    }
}
