package com.example.firstproject.Model;

public class CartItem {

    private Ecommerce product;
    private int quantity;

    public CartItem() {}

    public CartItem(Ecommerce product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }

    public Ecommerce getProduct() { return product; }
    public void setProduct(Ecommerce product) { this.product = product; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public int getSubtotal() { return product.getPrice() * quantity; }
}
