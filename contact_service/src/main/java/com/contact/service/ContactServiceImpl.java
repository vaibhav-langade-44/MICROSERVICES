package com.contact.service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.contact.entity.Contacts;

@Service
public class ContactServiceImpl implements ContactService {
	
	//fake list of contacts
	static List<Contacts> list = new ArrayList<>();
	
	static {
		list.add(new Contacts(1L, "suraj@gmail.com", "suraj", 1111L));
		list.add(new Contacts(2L, "chiko@gmail.com", "suraj", 1111L));
		list.add(new Contacts(3L, "pranali@gmail.com", "suraj", 1131L));
		list.add(new Contacts(3L, "pranali@gmail.com", "suraj", 1121L));
	}

	@Override
	public List<Contacts> getContactOfUser(Long userId) {
		return list.stream().filter(contact -> contact.getUserId().equals(userId)).collect(Collectors.toList());
	}

}
