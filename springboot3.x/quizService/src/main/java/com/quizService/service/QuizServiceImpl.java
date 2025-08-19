package com.quizService.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.quizService.entities.Quiz;
import com.quizService.repositories.QuizRepo;


@Service
public class QuizServiceImpl implements QuizService {
	
	private QuizRepo quizRepo;
	private QuestionService questionService;
	
	public QuizServiceImpl(QuizRepo quizRepo, QuestionService questionService ) {
		this.quizRepo=quizRepo;
		this.questionService=questionService;
	}

	//create quiz
	@Override
	public Quiz createQuiz(Quiz quiz) {
		return quizRepo.save(quiz);
	}

	//get all quiz
	@Override
	public List<Quiz> getAllQuiz() {
		//return  quizRepo.findAll();//working
		List<Quiz> quizzes = quizRepo.findAll();
		quizzes.stream().forEach(quiz ->{
			quiz.setQuestions(questionService.getQuestionOfQuiz(quiz.getQuizId()));
		});
		return quizzes;
	}

	//get quiz based on id
	@Override
	public Quiz getSingleQuiz(int id) {
		//return quizRepo.findById(id).orElseThrow(() -> new RuntimeException("id not found"));//working
		Quiz quiz = quizRepo.findById(id).orElseThrow(() -> new RuntimeException("id not found"));
		quiz.setQuestions(questionService.getQuestionOfQuiz(quiz.getQuizId()));
		return quiz;
	}

}
