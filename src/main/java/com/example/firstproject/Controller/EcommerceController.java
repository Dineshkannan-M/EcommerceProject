package com.example.firstproject.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.firstproject.Model.*;
import com.example.firstproject.Service.*;
import java.util.*;

import jakarta.servlet.http.HttpSession;

@Controller
public class EcommerceController {

	@Autowired
	UserService es;

	// ─── HELPERS ────────────────────────────────────────────────────────────

	private boolean isAdmin(HttpSession session) {
		User u = (User) session.getAttribute("user");
		return u != null && "ADMIN".equals(u.getRole());
	}

	private boolean isLoggedIn(HttpSession session) {
		return session.getAttribute("user") != null;
	}

	// ─── ADD PRODUCT (Admin only) ────────────────────────────────────────────

	@GetMapping("/home")
	public String homePage(HttpSession session) {
		if (!isAdmin(session)) return "redirect:/access-denied";
		return "index";
	}

	@GetMapping("/add")
	public String addPage(HttpSession session) {
		if (!isAdmin(session)) return "redirect:/access-denied";
		return "index";
	}

	@PostMapping("/abc")
	public String saveProduct(Ecommerce e, HttpSession session) {
		if (!isAdmin(session)) return "redirect:/access-denied";
		es.productsave(e);
		return "redirect:/getallproducts";
	}

	// ─── VIEW PRODUCTS (All logged-in users) ────────────────────────────────

	@GetMapping("/getallproducts")
	public String getAllProducts(Model m, HttpSession session) {
		if (!isLoggedIn(session)) return "redirect:/userlogin";
		List<Ecommerce> l = es.productselectall();
		m.addAttribute("products", l);
		return "productlist";
	}

	@GetMapping("/getspecifcproducts/{id}")
	public String getProduct(@PathVariable int id, Model m, HttpSession session) {
		if (!isLoggedIn(session)) return "redirect:/userlogin";
		Optional<Ecommerce> list = es.productselect(id);
		if (list.isPresent()) {
			m.addAttribute("products", list.get());
			return "productselect";
		} else {
			return "error";
		}
	}

	// ─── EDIT PRODUCT (Admin only) ───────────────────────────────────────────

	@GetMapping("/editproduct/{id}")
	public String editPage(@PathVariable int id, Model m, HttpSession session) {
		if (!isAdmin(session)) return "redirect:/access-denied";
		Optional<Ecommerce> e1 = es.productselect(id);
		if (e1.isPresent()) {
			m.addAttribute("products", e1.get());
			return "productupdate";
		} else {
			return "error";
		}
	}

	@PostMapping("/updateproduct")
	public String updateProduct(Ecommerce e, HttpSession session) {
		if (!isAdmin(session)) return "redirect:/access-denied";
		es.updateProduct(e);
		return "redirect:/getallproducts";
	}

	// ─── DELETE PRODUCT (Admin only) ─────────────────────────────────────────

	@GetMapping("/deleteproducts/{id}")
	public String deleteProduct(@PathVariable int id, HttpSession session) {
		if (!isAdmin(session)) return "redirect:/access-denied";
		es.productdelete(id);
		return "redirect:/getallproducts";
	}
}