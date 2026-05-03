package com.example.firstproject.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.firstproject.Model.*;
import com.example.firstproject.Repo.*;
import java.util.*;



@Service
public class UserService {

	@Autowired
	EcommerceRepo er;
	
	
	//save
	public void productsave(Ecommerce e)
	{
		er.save(e);
	}
	
	
	//select all
	public List<Ecommerce> productselectall()
	{
		return er.findAll();
	}
	
	
	//particular select
	public Optional<Ecommerce> productselect(int id)	{
		return er.findById(id);
	}
	
	
	//delete
	public void productdelete(int id)
	{
		er.deleteById(id);
	}

	//update
	public void updateProduct(Ecommerce e) {
		er.save(e);
	}
}