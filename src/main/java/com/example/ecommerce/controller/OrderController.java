package com.example.ecommerce.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.ecommerce.dto.OrderRequestDto;
import com.example.ecommerce.dto.OrderResponseDto;
import com.example.ecommerce.service.impl.Orderimp;

@RestController
@RequestMapping("api/order")
@Validated
public class OrderController {
	
	@Autowired
	private Orderimp orderservice;
	
	@PostMapping
	public ResponseEntity<String> moveorders(@RequestBody OrderRequestDto dto){
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		String Email = auth.getName();
		orderservice.moveorders(dto);
		return ResponseEntity.status(HttpStatus.CREATED).body(Email + " has Created Sucessfully");
	}
	
	@PatchMapping("/{id}")
	public ResponseEntity<?> updateorders(@RequestBody OrderRequestDto dto,@PathVariable Long id){
		
		orderservice.updateorders(dto,id);
		
		return ResponseEntity.status(HttpStatus.OK).body("Order Updated Sucessfully");
	}
	
	@GetMapping
	public OrderResponseDto getorders() {
		return orderservice.getorders();
	}
	
	
	
	
	
	
	
	

}
