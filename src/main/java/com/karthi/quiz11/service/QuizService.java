package com.karthi.quiz11.service;

import com.karthi.quiz11.dto.QuestionDto;
import com.karthi.quiz11.dto.SubmitDto;
import com.karthi.quiz11.entity.Question;
import com.karthi.quiz11.entity.Quiz;
import com.karthi.quiz11.repository.QuestionRepository;
import com.karthi.quiz11.repository.QuizRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class QuizService {
    final private QuizRepo quizRepo;
    final private QuestionRepository questionRepo;

    public Quiz createQuiz(String category, Integer noOfQuestions, String quizTitle) {
        List<Question> questions = questionRepo.createQuestionsForQuiz(category, noOfQuestions);

        Quiz quiz = new Quiz();
        quiz.setQuizName(quizTitle);
        quiz.setQuestions(questions);

        return quizRepo.save(quiz);
    }

    public List<QuestionDto> findQuizById(Integer id) {
        Quiz quiz =  quizRepo.findById(id).orElseThrow(
                () -> new RuntimeException("Quiz Not Found for the given id : " + id)
        );

        List<QuestionDto>  questions = new ArrayList<>();

        for(Question question : quiz.getQuestions()){
            QuestionDto questionDto = new QuestionDto(
                    question.getId(),
                    question.getQuestionTitle(),
                    question.getOption1(),
                    question.getOption2(),
                    question.getOption3(),
                    question.getOption4()
            );
            questions.add(questionDto);
        }
        return questions;
    }

    public Integer calculateScore(Integer id, List<SubmitDto> submitDto) {
//       Find the Quiz
        Quiz quiz = quizRepo.findById(id).orElseThrow(
                () -> new RuntimeException("Quiz Not Found for the given id : " + id)
            );
        Integer score = 0;

        Map<Long,Question> questionMap = new HashMap<>();

        for(Question question : quiz.getQuestions()){
            questionMap.put(question.getId(),question);
        }

        for(SubmitDto submitDto1 : submitDto){
            Question q1 = questionMap.get(submitDto1.id());
            System.out.println(q1);
            if(q1 != null && q1.getRightAnswer().equalsIgnoreCase(submitDto1.response())){
                score ++;
            }
        }
        return score;
    }
}
