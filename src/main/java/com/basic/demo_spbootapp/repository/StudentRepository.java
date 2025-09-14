package com.basic.demo_spbootapp.repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Repository;

import com.basic.demo_spbootapp.model.Student;

@Repository  //represent this class as repository deals with database
public class StudentRepository {  //repository is dao layer which send data to db here db is hashmap
	private Map<Long,Student> repo=new HashMap<>();
	
	public Student saveStudent(Student model) {
		repo.put(model.getId(),model);
		return model;
	}

	public List<Student> getAll() {
		
		return new ArrayList<Student>(repo.values());
	}
	
}
