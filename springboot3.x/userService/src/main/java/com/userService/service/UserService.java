package com.userService.service;

import java.util.List;

import com.userService.entities.User;

public interface UserService {
	
	//create user
	User createUser(User user);
	
	//update user
	User updateUser(User user , int userId);
	
	//get all user
	List<User> getAllUser();
	
	//get single user based on userId
	User getSingleUser(int id);
	
	//delete user
	void deleteUser(int id);


}
