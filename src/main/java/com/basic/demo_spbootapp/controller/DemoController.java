package com.basic.demo_spbootapp.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController  //this class will be registered as controller which takes 
@RequestMapping("/api/demo")
public class DemoController {
	@GetMapping  //getData ia api-used to get data,to retrive data
	public String getData() {
		return "hello good morning";

	}
}
