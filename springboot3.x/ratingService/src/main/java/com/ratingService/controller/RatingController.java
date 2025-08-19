package com.ratingService.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ratingService.entities.Rating;
import com.ratingService.service.RatingServiceImpl;


@RestController
@RequestMapping("/rating")
public class RatingController {
	
	private RatingServiceImpl ratingServiceImpl;
	
	public RatingController(RatingServiceImpl ratingServiceImpl) {
		this.ratingServiceImpl=ratingServiceImpl;
	}
	
	//create rating
	@PostMapping
	public Rating createRating(@RequestBody Rating rating) {
		return ratingServiceImpl.createRating(rating);
	}
	
	//get all ratings
	@GetMapping
	public List<Rating> getAllRatings() {
		return ratingServiceImpl.getAllRating();
	}
	
	//get all ratings by userId
	@GetMapping("/user/{userId}")
	public List<Rating> getAllRatingsByUserId(@PathVariable int userId) {
		return ratingServiceImpl.getAllRatingByUserId(userId);
	}
	//get all ratings by hotelId
	@GetMapping("/hotel/{hotelId}")
	public List<Rating> getAllRatingsByHotelId(@PathVariable int hotelId) {
		return ratingServiceImpl.getAllHotelsRating(hotelId);
	}
	
	//get single rating by rating Id
	@GetMapping("/rating/{ratingId}")
	public List<Rating> getSingleRatingId(@PathVariable int ratingId) {
		return ratingServiceImpl.getAllHotelsRating(ratingId);
	}
	
}
