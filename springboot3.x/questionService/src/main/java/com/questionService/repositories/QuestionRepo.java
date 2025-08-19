package com.questionService.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.questionService.entities.Question;

public interface QuestionRepo extends JpaRepository<Question, Integer> {

	 List<Question> findByQuizId(int quizId);
	
}
