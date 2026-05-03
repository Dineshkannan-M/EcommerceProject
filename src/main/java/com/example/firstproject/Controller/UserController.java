package com.example.firstproject.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.firstproject.Model.*;
import com.example.firstproject.Service.*;

import jakarta.servlet.http.HttpSession;

@Controller
public class UserController {

	@Autowired
	UsssService us;

	// ─── USER LOGIN ─────────────────────────────────────────────────────────

	@GetMapping("/userlogin")
	public String showUserLogin() {
		return "loginpage";
	}

	@GetMapping("/userregister")
	public String showRegister() {
		return "register";
	}

	/** Register — always creates a USER role account */
	@PostMapping("/reg")
	public String register(User u) {
		u.setRole("USER");
		boolean status = us.register(u);
		if (status)
			return "redirect:/userlogin?registered=true";
		else
			return "redirect:/userregister?error=exists";
	}

	/** Single login endpoint — role decides where to redirect */
	@PostMapping("/log")
	public String login(@RequestParam String username,
						@RequestParam String password,
						HttpSession s) {
		User u = us.loginpg(username, password);
		if (u != null) {
			s.setAttribute("user", u);
			s.setAttribute("cartCount", 0);
			if ("ADMIN".equals(u.getRole())) {
				return "redirect:/getallproducts";   // admin lands on product list (full access)
			} else {
				return "redirect:/getallproducts";   // user also lands on product list (limited access)
			}
		} else {
			return "redirect:/userlogin?error=true";
		}
	}

	// ─── ADMIN LOGIN ─────────────────────────────────────────────────────────

	@GetMapping("/adminlogin")
	public String showAdminLogin() {
		return "adminlogin";
	}

	@PostMapping("/adminlog")
	public String adminLogin(@RequestParam String username,
						@RequestParam String password,
						HttpSession s) {
		User u = us.loginpg(username, password);
		if (u != null && "ADMIN".equals(u.getRole())) {
			s.setAttribute("user", u);
			s.setAttribute("cartCount", 0);
			return "redirect:/getallproducts";
		} else {
			return "redirect:/adminlogin?error=true";
		}
	}

	// ─── LOGOUT ──────────────────────────────────────────────────────────────

	@GetMapping("/logout")
	public String logout(HttpSession s) {
		s.invalidate();
		return "redirect:/userlogin";
	}

	// ─── ACCESS DENIED ───────────────────────────────────────────────────────

	@GetMapping("/access-denied")
	public String accessDenied(Model m) {
		return "access-denied";
	}
}
