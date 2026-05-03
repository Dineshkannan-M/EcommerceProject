package com.example.firstproject.Model;

import java.time.LocalDate;

import jakarta.persistence.*;

@Entity
@Table(name="orders")
public class Order {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	int id;
	int userid;
	int productid;
	int quantity;
	int price;
	LocalDate orderDate;
	public Order() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Order(int userid, int productid, int quantity, int price, LocalDate orderDate) {
		super();
		this.userid = userid;
		this.productid = productid;
		this.quantity = quantity;
		this.price = price;
		this.orderDate = orderDate;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public int getUserid() {
		return userid;
	}
	public void setUserid(int userid) {
		this.userid = userid;
	}
	public int getProductid() {
		return productid;
	}
	public void setProductid(int productid) {
		this.productid = productid;
	}
	public int getQuantity() {
		return quantity;
	}
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	public int getPrice() {
		return price;
	}
	public void setPrice(int price) {
		this.price = price;
	}
	public LocalDate getOrderDate() {
		return orderDate;
	}
	public void setOrderDate(LocalDate orderDate) {
		this.orderDate = orderDate;
	}
	
	
}
