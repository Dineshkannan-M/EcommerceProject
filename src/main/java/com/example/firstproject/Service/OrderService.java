package com.example.firstproject.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.firstproject.Model.*;
import com.example.firstproject.Repo.*;

@Service
public class OrderService {

	@Autowired
	OrderRepo r;

	@Autowired
	EcommerceRepo er;

	public void placeorder(Order o) {
		o.setOrderDate(LocalDate.now());
		r.save(o);
		
		// Deduct stock
		Optional<Ecommerce> productOpt = er.findById(o.getProductid());
		if (productOpt.isPresent()) {
			Ecommerce p = productOpt.get();
			int newQuantity = p.getQuantity() - o.getQuantity();
			p.setQuantity(Math.max(0, newQuantity));
			er.save(p);
		}
	}

	public List<Order> getOrdersByUserId(int userId) {
		return r.findByUserid(userId);
	}
}
