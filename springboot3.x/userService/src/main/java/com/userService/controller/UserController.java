package com.userService.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.userService.entities.User;
import com.userService.service.UserServiceImpl;

@RestController
@RequestMapping("/users")
public class UserController {

	private UserServiceImpl userServiceImpl;
	
	public UserController(UserServiceImpl userServiceImpl) {
		this.userServiceImpl=userServiceImpl;
	}
	
	
	//create user
	@PostMapping
	public User createUser(@RequestBody User user) {
		return userServiceImpl.createUser(user);
	}
	
	
	//update user -- not working
	@PutMapping("/{userId}")
	public User createUser(@RequestBody User user, @PathVariable int userId)
	{
		return userServiceImpl.updateUser(user, userId);
	}
	
	//get all user
	@GetMapping
	public List<User> getAllUser(){
		return userServiceImpl.getAllUser();
	}
	
	// get single user
	@GetMapping("/{userId}")
	public User createUser(@PathVariable int userId)
	{
		return userServiceImpl.getSingleUser(userId);
	}
	
	//delete user
	@DeleteMapping("/{userId}")
	public void deleteUser(@PathVariable int userId) {
		userServiceImpl.deleteUser(userId);
	}
	
	
}
