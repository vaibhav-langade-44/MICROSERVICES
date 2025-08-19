package com.questionService.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.questionService.entities.Question;
import com.questionService.service.QuestionServiceImpl;

@RestController
@RequestMapping("/question")
public class QuestionController {
	
	private QuestionServiceImpl questionServiceImpl;
	
	public QuestionController(QuestionServiceImpl questionServiceImpl) {
		this.questionServiceImpl=questionServiceImpl;
	}
	
	//create question
	@PostMapping
	public Question createQuestion(@RequestBody Question question) {
		return questionServiceImpl.createQuestion(question);
	}
	
	//get all question
	@GetMapping
	public List<Question> getAllQuestion(){
		return questionServiceImpl.getAllQuestion();
	}
	
	// get based on questionId
	@GetMapping("/{questionId}")
	public Question getSingleQuestionUsingQuestionId(@PathVariable int questionId) {
		return questionServiceImpl.getSingleQuestion(questionId);
	}
	
	// get all question based on quizId
	@GetMapping("/quiz/{quizId}")
	public List<Question> getAllQueBasedOnQuizId(@PathVariable int quizId){
		return questionServiceImpl.getAllQuestionBasedOnQuizId(quizId);
	}
	

}
