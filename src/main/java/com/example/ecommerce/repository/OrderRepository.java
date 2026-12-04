package com.example.ecommerce.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.ecommerce.entity.Order;
import com.example.ecommerce.entity.Userentity;

public interface OrderRepository extends JpaRepository<Order,Long>{
	
	Optional<Order> findByUser(Userentity user);
	
	
	Optional<Order>findByOrderIdAndUser(Long Id,Userentity user);

}
