package com.quizService.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.quizService.entities.Quiz;

public interface QuizRepo extends JpaRepository<Quiz, Integer> {

	
}
