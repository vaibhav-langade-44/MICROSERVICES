package com.ratingService.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ratingService.entities.Rating;
import com.ratingService.repositories.RatingRepo;

@Service
public class RatingServiceImpl implements RatingService {
	
	private RatingRepo ratingRepo;
	
	public RatingServiceImpl(RatingRepo ratingRepo) {
		this.ratingRepo= ratingRepo;
	}

	//create rating
	@Override
	public Rating createRating(Rating rating) {
		return ratingRepo.save(rating);
	}

	//get all rating by user
	@Override
	public List<Rating> getAllRatingByUserId(int userId) {
		return ratingRepo.findByUserId(userId);
	}
	
	@Override
	public List<Rating> getAllHotelsRating(int hotelId) {
		return ratingRepo.findByHotelId(hotelId);
	}

	@Override
	public List<Rating> getAllRating() {
		return ratingRepo.findAll();
	}

	@Override
	public Rating getSingleRating(int ratingId) {
		return ratingRepo.findById(ratingId).orElseThrow(() -> new RuntimeException("Id not found"));
	}

}
