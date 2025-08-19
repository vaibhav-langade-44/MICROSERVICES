package com.userService.service;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.userService.entities.Hotel;
import com.userService.entities.Rating;

@Service
//@FeignClient(url = "http://localhost:8083" , value = "rating-service")
public interface RatingService {
	
	//get all ratings
	@GetMapping("/rating/user/{userId}")
	List<Rating> getAllRatings(@PathVariable int userId);
	
//	@GetMapping("/hotel/user/{userId}")
//	List<Hotel> getAllHotelsByUserId(@PathVariable int userId);
	
//	@GetMapping("/{userId}")
//	Rating getSingleRatingsByUser(@PathVariable int userId);
	

}
