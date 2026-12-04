package com.example.ecommerce.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.ecommerce.dto.OrderRequestDto;
import com.example.ecommerce.service.impl.OrderServiceImpl;

@RestController
@RequestMapping("/api/order")
public class OrderController {
	
	@Autowired
	private  OrderServiceImpl orderservice;
	
	
	
	@PostMapping
	public ResponseEntity<String> addorder(@RequestBody OrderRequestDto dto){
		orderservice.addorder(dto);
		return ResponseEntity.status(HttpStatus.CREATED).body("Order Created");
		
	}
	
	

}
