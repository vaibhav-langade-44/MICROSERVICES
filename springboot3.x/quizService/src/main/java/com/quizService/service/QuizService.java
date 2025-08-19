package com.quizService.service;

import java.util.List;

import com.quizService.entities.Quiz;

public interface QuizService {
	
	//create quiz
	Quiz createQuiz(Quiz quiz);
	
	//get all quiz
	List<Quiz> getAllQuiz();
	
	//get single quiz on id basis
	Quiz getSingleQuiz(int id);
	
}
