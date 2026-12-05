package com.example.ecommerce.dto;

import java.math.BigDecimal;

public class OrderItemResponseDto {
	 public OrderItemResponseDto() {
		super();
	}
	 public OrderItemResponseDto(Long orderItemId, BigDecimal price, String product, BigDecimal quantity) {
		super();
		this.orderItemId = orderItemId;
		this.price = price;
		this.product = product;
		this.quantity = quantity;
	}
	 public Long getOrderItemId() {
		return orderItemId;
	}
	public void setOrderItemId(Long orderItemId) {
		this.orderItemId = orderItemId;
	}
	public BigDecimal getPrice() {
		return price;
	}
	public void setPrice(BigDecimal price) {
		this.price = price;
	}
	public String getProduct() {
		return product;
	}
	public void setProduct(String product) {
		this.product = product;
	}
	public BigDecimal getQuantity() {
		return quantity;
	}
	public void setQuantity(BigDecimal quantity) {
		this.quantity = quantity;
	}
	 private Long orderItemId;
	 private BigDecimal price;
	 private String product;
	 private BigDecimal quantity;

}
