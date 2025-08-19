package com.questionService.service;

import java.util.List;

import com.questionService.entities.Question;

public interface QuestionService {
	
	//create quiz
	Question createQuestion(Question question);
	
	//get all quiz
	List<Question> getAllQuestion();
	
	//get single quiz on id basis
	Question getSingleQuestion(int id);
	
	// get all question based on quizId
	List<Question> getAllQuestionBasedOnQuizId(int quizId);
	
}
