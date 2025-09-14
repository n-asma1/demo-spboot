package com.basic.demo_spbootapp.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.basic.demo_spbootapp.model.User;
import com.basic.demo_spbootapp.repository.UserRepository;

@Service  //to represent as business logic class
public class UserService {
	private UserRepository userRepository;

	public UserService(UserRepository userRepository) {
		super();
		this.userRepository = userRepository;
	}
	
	public User saveUser(User model) {
		return userRepository.saveUser(model);

	}
	public List<User> getAll() {
		return userRepository.getAll();

	}

	public User getUserById(Long id) {
		
		return userRepository.getUserById(id);
	}
}
