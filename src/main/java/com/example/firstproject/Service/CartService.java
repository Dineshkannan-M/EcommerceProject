package com.example.firstproject.Service;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.firstproject.Model.CartItem;
import com.example.firstproject.Model.Ecommerce;

import jakarta.servlet.http.HttpSession;

@Service
public class CartService {

    @Autowired
    UserService productService;

    @SuppressWarnings("unchecked")
    private Map<Integer, CartItem> getCartMap(HttpSession session) {
        Map<Integer, CartItem> cart = (Map<Integer, CartItem>) session.getAttribute("cart");
        if (cart == null) {
            cart = new LinkedHashMap<>();
            session.setAttribute("cart", cart);
        }
        return cart;
    }

    public void addToCart(HttpSession session, int productId) {
        Map<Integer, CartItem> cart = getCartMap(session);
        if (cart.containsKey(productId)) {
            cart.get(productId).setQuantity(cart.get(productId).getQuantity() + 1);
        } else {
            productService.productselect(productId)
                .ifPresent(p -> cart.put(productId, new CartItem(p, 1)));
        }
        refreshCount(session, cart);
    }

    public Collection<CartItem> getCart(HttpSession session) {
        return getCartMap(session).values();
    }

    public void removeFromCart(HttpSession session, int productId) {
        Map<Integer, CartItem> cart = getCartMap(session);
        cart.remove(productId);
        refreshCount(session, cart);
    }

    public void updateQuantity(HttpSession session, int productId, int quantity) {
        Map<Integer, CartItem> cart = getCartMap(session);
        if (quantity <= 0) cart.remove(productId);
        else if (cart.containsKey(productId)) cart.get(productId).setQuantity(quantity);
        refreshCount(session, cart);
    }

    public void clearCart(HttpSession session) {
        session.removeAttribute("cart");
        session.setAttribute("cartCount", 0);
    }

    public int getCartTotal(HttpSession session) {
        return getCartMap(session).values().stream().mapToInt(CartItem::getSubtotal).sum();
    }

    private void refreshCount(HttpSession session, Map<Integer, CartItem> cart) {
        int count = cart.values().stream().mapToInt(CartItem::getQuantity).sum();
        session.setAttribute("cartCount", count);
    }
}
