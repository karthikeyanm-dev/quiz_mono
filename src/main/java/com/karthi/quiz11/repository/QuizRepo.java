package com.karthi.quiz11.repository;

import com.karthi.quiz11.entity.Quiz;
import org.springframework.data.jpa.repository.JpaRepository;

public interface QuizRepo extends JpaRepository<Quiz,Integer> {
}
