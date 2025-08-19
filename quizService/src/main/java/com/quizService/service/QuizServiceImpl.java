package com.quizService.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.quizService.entities.Quiz;
import com.quizService.repositories.QuizRepo;

@Service
public class QuizServiceImpl implements QuizService {
	
	@Autowired
	private QuizRepo quizRepo;
	
	@Autowired
	private QuestionClient questionClient;
	
//	@Autowired
//	public QuizServiceImpl(QuizRepo quizRepo) {
//		this.quizRepo=quizRepo;
//	}

	@Override
	public Quiz createQuiz(Quiz quiz) {
		Quiz quizSave = quizRepo.save(quiz);
		return quizSave;
	}

	@Override
	public List<Quiz> getAllQuiz() {
	    List<Quiz> allQuiz = quizRepo.findAll();

	    // Instead of using map, you should use forEach because you're not transforming the list
	    allQuiz.forEach(quiz -> {
	        quiz.setQuestions(questionClient.getAllQuestionOfQuiz(quiz.getQuizId()));
	    });

	    return allQuiz;
	}

	@Override
	public Quiz getQuiz(int id) {
		Quiz getQuiz = quizRepo.findById(id).orElseThrow(() -> new RuntimeException("quiz with this "+ id +" id is not found"));
		getQuiz.setQuestions(questionClient.getAllQuestionOfQuiz(getQuiz.getQuizId()));
		return getQuiz;
	}

}
