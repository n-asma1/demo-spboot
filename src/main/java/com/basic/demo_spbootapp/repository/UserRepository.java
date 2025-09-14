package com.basic.demo_spbootapp.repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;

import org.springframework.stereotype.Repository;

import com.basic.demo_spbootapp.model.User;

@Repository
public class UserRepository {
	private Map<Long, User> repo=new HashMap<>();
	
	public User saveUser(User model) {
		repo.put(model.getId(), model);
		return model;
	}
	public List<User> getAll() {
		return new ArrayList<User>(repo.values());

	}
	public User getUserById(Long id) {
		List<User> all=this.getAll();
		User user=null;
		ListIterator<User> itr=all.listIterator();
		while(itr.hasNext()) {
			User obj=itr.next();
			if(obj.getId()==id) {
				user=obj;
				break;
			}
		}
		return user;
	}
}
