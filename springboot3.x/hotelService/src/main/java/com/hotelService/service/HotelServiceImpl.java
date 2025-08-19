package com.hotelService.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.hotelService.entities.Hotel;
import com.hotelService.repositories.HotelRepo;

@Service
public class HotelServiceImpl implements HotelService {
	
	private HotelRepo hotelRepo;
	
	public HotelServiceImpl(HotelRepo hotelRepo) {
		this.hotelRepo=hotelRepo;
	}

	//create hotel
	@Override
	public Hotel createHotel(Hotel hotel) {
		return hotelRepo.save(hotel);
	}

	//get all hotel
	@Override
	public List<Hotel> getAllHotel() {
		return hotelRepo.findAll();
	}

	//get single hotel
	@Override
	public Hotel getSingleHotel(int hotelId) {
		return hotelRepo.findById(hotelId).orElseThrow(() -> new RuntimeException("Id not found"));
	}

}
