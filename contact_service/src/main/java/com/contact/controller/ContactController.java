package com.contact.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.contact.entity.Contacts;
import com.contact.service.ContactServiceImpl;

@RestController
@RequestMapping("/contact")
public class ContactController {
	
	@Autowired
	private ContactServiceImpl service;

	@GetMapping("/user/{userId}")
	public List<Contacts> getAllContacts(@PathVariable("userId") Long userId){
		return service.getContactOfUser(userId);
	}
	
}

