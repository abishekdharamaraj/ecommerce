package com.example.ecommerce.service.impl;

import com.example.ecommerce.dto.OrderRequestDto;
import com.example.ecommerce.dto.OrderResponseDto;

public interface Orderimp {

	void moveorders(OrderRequestDto dto);

	void updateorders(OrderRequestDto dto, Long id);

	OrderResponseDto getorders();

}
