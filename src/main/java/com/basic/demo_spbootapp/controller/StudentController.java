package com.basic.demo_spbootapp.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.basic.demo_spbootapp.model.Student;
import com.basic.demo_spbootapp.service.StudentService;

@RestController
@RequestMapping("/api/Student")  
public class StudentController {
	private StudentService studentService; //no need to create obj,we r creating var which is studentService for StudentService
	public StudentController(StudentService studentService) {
		super();
		this.studentService=studentService;  //when constructor is called then it creates obj automatically for studentService
	}
	
	@PostMapping    //to post the data
	public Student saveStudent(@RequestBody Student model) {  //it takes data from user
		//@RequestBody is for fetching JSON convert it to java ,if we dont give it stores null values
		return studentService.saveStudent(model);
	}
	@GetMapping
	private List<Student> getStudent(){
		return studentService.getAll();
	}

}
