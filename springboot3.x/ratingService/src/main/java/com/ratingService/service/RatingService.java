package com.ratingService.service;

import java.util.List;

import com.ratingService.entities.Rating;

public interface RatingService {
	
	//create rating
	Rating createRating(Rating rating);
	
	//get all ratings by user
	List<Rating> getAllRatingByUserId(int userId);
	
	//get all ratings of hotel
	List<Rating> getAllHotelsRating(int hotelId);
	
	//get all rating
	List<Rating> getAllRating();

	//get single rating
	Rating getSingleRating(int ratingId);
	
	
}
