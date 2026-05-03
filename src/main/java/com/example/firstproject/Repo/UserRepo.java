package com.example.firstproject.Repo;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.firstproject.Model.*;

import java.util.List;

public interface UserRepo extends JpaRepository<User,Integer>{
	List<User> findByUsernameAndPassword(String username,String password);
	List<User> findByUsername(String username);
}
