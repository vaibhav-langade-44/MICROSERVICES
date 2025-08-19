package com.hotelService.service;

import java.util.List;

import com.hotelService.entities.Hotel;

public interface HotelService {
	
	//create hotel
	Hotel createHotel(Hotel hotel);
	
	//get all hotel
	List<Hotel> getAllHotel();
	
	//get single hotel
	Hotel getSingleHotel(int hotelId);

}
