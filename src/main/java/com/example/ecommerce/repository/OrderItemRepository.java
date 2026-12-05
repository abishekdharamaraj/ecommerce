package com.example.ecommerce.repository;

import java.util.List;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.ecommerce.entity.Order;
import com.example.ecommerce.entity.OrderItem;

public interface OrderItemRepository extends JpaRepository<OrderItem,Long> {

	@EntityGraph(attributePaths = {"product"})
	List<OrderItem> findByOrder(Order order);

}
