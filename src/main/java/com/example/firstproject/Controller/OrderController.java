package com.example.firstproject.Controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.firstproject.Model.*;
import com.example.firstproject.Service.*;

import jakarta.servlet.http.HttpSession;

@Controller
public class OrderController {
	@Autowired
	UsssService es;
	
	@Autowired
	UserService ps;
	
	
	@GetMapping("/orders/{id}")
	public String order1(@PathVariable int id,Model m,HttpSession s){
		User u=(User)s.getAttribute("user");
		if(u==null) {
			return "redirect:/userlogin";
		}
		
		Optional<Ecommerce> list=ps.productselect(id);
		
		if(list.isPresent()) {
			m.addAttribute("products",list.get());
			return "productselect";
		}
		
		return "error";
	}
	
}
