package com.userService.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.userService.entities.User;
import com.userService.repositories.UserRepo;

@Service
public class UserServiceImpl implements UserService {
	
	private UserRepo userRepo;
	
//	private RatingService ratingService;
	
	public UserServiceImpl(UserRepo userRepo ) {
		this.userRepo=userRepo;
//		this.ratingService=ratingService;
	}

	//create user
	@Override
	public User createUser(User user) {
		return userRepo.save(user);
	}
	
	// update user -- not working
	@Override
	public User updateUser(User user, int userId) {
	    // Fetch the existing user from the database
	    User savedUser = userRepo.findById(userId)
	        .orElseThrow(() -> new RuntimeException("User with ID " + userId + " not found."));

	    // Update fields with new values (only if not null)
	    savedUser.setName(user.getName());
	    savedUser.setEmail(user.getEmail());
	    savedUser.setAbout(user.getAbout());
	    
	    // Save the updated user entity
	    return userRepo.save(savedUser);
	}
	
	
	//get all user
	@Override
	public List<User> getAllUser() {
		List<User> allUser = userRepo.findAll();
		return allUser;
	}

	//get single user based on id
	@Override
	public User getSingleUser(int userId) {
		//get user Data from
		User savedUser = userRepo.findById(userId).orElseThrow(() -> new RuntimeException("Id not found."));
//		savedUser.setRatings(ratingService.getAllRatings(savedUser.getUserId()));
		return savedUser;
	}

	@Override
	public void deleteUser(int userId) {
		User deleteUser = userRepo.findById(userId).orElseThrow(() -> new RuntimeException("Id not found."));
		userRepo.delete(deleteUser);
		
	}

	

}
