package com.quizService.service;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.quizService.entities.Question;

@FeignClient(url = "http://localhost:8082", value = "question-service")
public interface QuestionClient {

	@GetMapping("/question/quiz/{quizId}")
	List<Question> getAllQuestionOfQuiz(@PathVariable int quizId);
}


