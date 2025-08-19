package com.questionService.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.questionService.entities.Question;
import com.questionService.repositories.QuestionRepo;


@Service
public class QuestionServiceImpl implements QuestionService {
	
	private QuestionRepo questionRepo;
	
	public QuestionServiceImpl(QuestionRepo questionRepo) {
		this.questionRepo=questionRepo;
	}
	

	//create question
	@Override
	public Question createQuestion(Question question) {
		return questionRepo.save(question);
	}

	//get All question
	@Override
	public List<Question> getAllQuestion() {
		return questionRepo.findAll();
	}

	// get question based on questionId
	@Override
	public Question getSingleQuestion(int id) {
		return questionRepo.findById(id).orElseThrow(() -> new RuntimeException("Id not found"));
	}


	// get all question based on quizId
	@Override
	public List<Question> getAllQuestionBasedOnQuizId(int quizId) {
		return questionRepo.findByQuizId(quizId);
	}

}
