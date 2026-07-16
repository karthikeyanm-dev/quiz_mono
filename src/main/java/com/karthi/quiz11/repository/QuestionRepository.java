package com.karthi.quiz11.repository;

import com.karthi.quiz11.entity.Question;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface QuestionRepository extends JpaRepository<Question,Integer> {
    List<Question> findByCategoryIgnoreCase(String category);

    @Query("""
            select q from questions q
                    where (q.category = :category)
                    order by rand()
                    LIMIT :noOfQuestions
        """)
    List<Question> createQuestionsForQuiz(String category, Integer noOfQuestions);
}
