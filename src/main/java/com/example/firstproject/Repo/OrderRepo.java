package com.example.firstproject.Repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.firstproject.Model.*;

public interface OrderRepo extends JpaRepository<Order,Integer> {
    List<Order> findByUserid(int userid);
}
