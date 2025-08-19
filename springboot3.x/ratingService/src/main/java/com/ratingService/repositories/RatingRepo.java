package com.ratingService.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ratingService.entities.Rating;

public interface RatingRepo extends JpaRepository<Rating, Integer> {

	//find by hotelId
	List<Rating> findByHotelId(int hotelId);
	
	//find by userId
	List<Rating> findByUserId(int userId);
	
}
