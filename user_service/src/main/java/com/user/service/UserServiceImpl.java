package com.user.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.user.entity.User;

@Service
public class UserServiceImpl implements UserService {
	
	static List<User> list = new ArrayList<>();
	
	static {
		list.add(new User(1111L, "suraj", "9876545676"));
		list.add(new User(1131L, "akash", "976767"));
		list.add(new User(1121L, "pawan", "987676"));
	}

	@Override
	public User getUser(Long id) {
		return list.stream().filter(user -> user.getUserId().equals(id)).findAny().orElse(null);
	}
	
	

}
