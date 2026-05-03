package com.example.firstproject.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.firstproject.Model.*;
import com.example.firstproject.Repo.*;

import jakarta.annotation.PostConstruct;

@Service
public class UsssService {
	@Autowired
	UserRepo r;
	
	@PostConstruct
	public void initAdmin() {
		if(r.findByUsername("admin").isEmpty()) {
			User admin = new User("admin", "admin123", "admin@shopzone.com", "Admin HQ");
			admin.setRole("ADMIN");
			r.save(admin);
		}
	}
	
	public boolean register(User u) {
		if(!r.findByUsername(u.getUsername()).isEmpty()) {
			return false;
		}
//		else {.}
		r.save(u);
		return true;
	}
	
	public User loginpg(String username,String password) {
		java.util.List<User> users = r.findByUsernameAndPassword(username, password);
		return users.isEmpty() ? null : users.get(0);
	}

}
