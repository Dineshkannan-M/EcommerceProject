package com.example.firstproject.Controller;

import java.util.Collection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.firstproject.Model.*;
import com.example.firstproject.Service.*;

import jakarta.servlet.http.HttpSession;

@Controller
public class CartController {

    @Autowired CartService cartService;
    @Autowired OrderService orderService;

    @GetMapping("/cart")
    public String viewCart(HttpSession session, Model m) {
        User u = (User) session.getAttribute("user");
        if (u == null) return "redirect:/userlogin";
        m.addAttribute("cart", cartService.getCart(session));
        m.addAttribute("total", cartService.getCartTotal(session));
        m.addAttribute("user", u);
        return "cart";
    }

    @PostMapping("/cart/add/{id}")
    public String addToCart(@PathVariable int id, HttpSession session) {
        if (session.getAttribute("user") == null) return "redirect:/userlogin";
        cartService.addToCart(session, id);
        return "redirect:/getallproducts";
    }

    @PostMapping("/cart/remove/{id}")
    public String removeFromCart(@PathVariable int id, HttpSession session) {
        cartService.removeFromCart(session, id);
        return "redirect:/cart";
    }

    @PostMapping("/cart/update/{id}")
    public String updateQuantity(@PathVariable int id,
                                  @RequestParam int quantity,
                                  HttpSession session) {
        cartService.updateQuantity(session, id, quantity);
        return "redirect:/cart";
    }

    @GetMapping("/cart/checkout")
    public String checkout(HttpSession session, Model m) {
        User u = (User) session.getAttribute("user");
        if (u == null) return "redirect:/userlogin";
        Collection<CartItem> cart = cartService.getCart(session);
        if (cart.isEmpty()) return "redirect:/cart";
        m.addAttribute("cart", cart);
        m.addAttribute("total", cartService.getCartTotal(session));
        m.addAttribute("user", u);
        return "checkout";
    }

    @PostMapping("/cart/placeorder")
    public String placeOrder(HttpSession session) {
        User u = (User) session.getAttribute("user");
        if (u == null) return "redirect:/userlogin";
        for (CartItem item : cartService.getCart(session)) {
            orderService.placeorder(new Order(
                u.getId(),
                item.getProduct().getId(),
                item.getQuantity(),
                item.getSubtotal(),
                null
            ));
        }
        cartService.clearCart(session);
        return "redirect:/ordersuccess";
    }

    @GetMapping("/ordersuccess")
    public String orderSuccess(HttpSession session, Model m) {
        User u = (User) session.getAttribute("user");
        if (u == null) return "redirect:/userlogin";
        m.addAttribute("user", u);
        return "ordersuccess";
    }
}
