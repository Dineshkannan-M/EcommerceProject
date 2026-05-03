package com.example.firstproject.Model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="users")
public class User {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	int id;

	@Column(unique=true, nullable=false)
	String username;
	String password;
	String email;
	String address;

	/** "ADMIN" or "USER" */
	@Column(nullable=false)
	String role = "USER";

	public User() {
		super();
	}

	public User(String username, String password, String email, String address) {
		super();
		this.username = username;
		this.password = password;
		this.email = email;
		this.address = address;
		this.role = "USER";
	}

	public int getId() { return id; }
	public void setId(int id) { this.id = id; }

	public String getUsername() { return username; }
	public void setUsername(String username) { this.username = username; }

	public String getPassword() { return password; }
	public void setPassword(String password) { this.password = password; }

	public String getEmail() { return email; }
	public void setEmail(String email) { this.email = email; }

	public String getAddress() { return address; }
	public void setAddress(String address) { this.address = address; }

	public String getRole() { return role != null ? role : "USER"; }
	public void setRole(String role) { this.role = role; }

	public boolean isAdmin() { return "ADMIN".equals(this.role); }
}
