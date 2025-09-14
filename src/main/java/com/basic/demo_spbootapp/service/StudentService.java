package com.basic.demo_spbootapp.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.basic.demo_spbootapp.model.Student;
import com.basic.demo_spbootapp.repository.StudentRepository;

@Service //represent this class as business logic
public class StudentService {
	private StudentRepository studentRepository;
	public StudentService(StudentRepository studentRepository) {
		this.studentRepository = studentRepository;

	}
	public Student saveStudent(Student model) {
		
		return studentRepository.saveStudent(model);
	}
	public List<Student> getAll() {
		return studentRepository.getAll();
		
	}
}
