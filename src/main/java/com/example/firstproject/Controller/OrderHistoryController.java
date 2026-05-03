package com.example.firstproject.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.firstproject.Model.User;
import com.example.firstproject.Service.OrderService;

import jakarta.servlet.http.HttpSession;

@Controller
public class OrderHistoryController {

    @Autowired
    OrderService orderService;

    @GetMapping("/myorders")
    public String myOrders(HttpSession session, Model m) {
        User u = (User) session.getAttribute("user");
        if (u == null) return "redirect:/userlogin";
        m.addAttribute("orders", orderService.getOrdersByUserId(u.getId()));
        m.addAttribute("user", u);
        return "myorders";
    }
}
