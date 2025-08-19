package com.quizService.service;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.quizService.entities.Question;

@FeignClient( url = "http://localhost:8082" , value = "question-service")
public interface QuestionService {
	
	@GetMapping("/question/quiz/{quizId}")
	public List<Question> getQuestionOfQuiz(@PathVariable int quizId);

}
