package com.hotelService.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.hotelService.entities.Hotel;
import com.hotelService.service.HotelServiceImpl;

@RestController
@RequestMapping("/hotels")
public class HotelController {

	private HotelServiceImpl hotelServiceImpl;
	
	public HotelController(HotelServiceImpl hotelServiceImpl) {
		this.hotelServiceImpl=hotelServiceImpl;
	}
	
	//create hotel
	@PostMapping
	public Hotel createHotel(@RequestBody Hotel hotel) {
		return hotelServiceImpl.createHotel(hotel);
	}
	
	//get all hotels
	@GetMapping
	public List<Hotel> getAllHotels(){
		return hotelServiceImpl.getAllHotel();
	}
	
	//get single hotel
	@GetMapping("/{hotelId}")
	public Hotel getSingleHotel(@PathVariable int hotelId) {
		return hotelServiceImpl.getSingleHotel(hotelId);
	}
	
	
	
	
	
	
	
	
	
	
	
	
}
