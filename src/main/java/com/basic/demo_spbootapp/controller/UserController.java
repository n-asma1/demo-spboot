package com.basic.demo_spbootapp.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.basic.demo_spbootapp.model.User;
import com.basic.demo_spbootapp.service.UserService;

@RestController
@RequestMapping("/api/User")
public class UserController {
	private UserService userService; //global variable

	public UserController(UserService userService) {
		super();
		this.userService = userService;
	}
	@PostMapping
	public User saveuser(@RequestBody User model) {
		return userService.saveUser(model);

	}
	@GetMapping
	public List<User> getAll() {
		return userService.getAll();

	}
	@GetMapping("/{id}")
	public User getUserById(@PathVariable Long id) {
		return userService.getUserById(id);

	}
}
