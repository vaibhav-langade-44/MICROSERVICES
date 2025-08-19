package com.userService.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.userService.entities.User;

public interface UserRepo extends JpaRepository<User, Integer> {
	
}
