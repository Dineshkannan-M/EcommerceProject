package com.example.firstproject.Repo;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.firstproject.Model.*;



public interface EcommerceRepo extends JpaRepository<Ecommerce,Integer> {

}