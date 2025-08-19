package com.quizService.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.quizService.entities.Quiz;
import com.quizService.service.QuizServiceImpl;

@RestController
@RequestMapping("/quiz")
public class QuizController {
	
	@Autowired
	private QuizServiceImpl quizServiceImpl;
	

//	public QuizController(QuizServiceImpl quizServiceImpl) {
//		this.quizServiceImpl=quizServiceImpl;
//	}

	//create quiz
	@PostMapping("/create")
	public Quiz createQuiz(@RequestBody Quiz quiz) {
		return  quizServiceImpl.createQuiz(quiz);
	}
	
	//get all quiz
	@GetMapping("/list")
	public List<Quiz> getAllQuiz(){
		return quizServiceImpl.getAllQuiz();
	}
	
	//get single quiz
	@GetMapping("/{id}")
	public Quiz getSingleQuiz(@PathVariable int id){
		return quizServiceImpl.getQuiz(id);
	}
	
}




