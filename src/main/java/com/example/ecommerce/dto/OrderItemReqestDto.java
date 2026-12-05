package com.example.ecommerce.dto;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;


public class OrderItemReqestDto {
	

	  public OrderItemReqestDto() {
		super();
	}

	  public OrderItemReqestDto(List<String> product, BigDecimal price, Integer quantity) {
		super();
		this.product = product;
		this.price = price;
		this.quantity = quantity;
	}

	  public List<String> getProduct() {
		return product;
	}

	public void setProduct(List<String> product) {
		this.product = product;
	}

	public BigDecimal getPrice() {
		return price;
	}

	public void setPrice(BigDecimal price) {
		this.price = price;
	}

	public Integer getQuantity() {
		return quantity;
	}

	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}

	  private List<String> product = new ArrayList<>();
	  
	  private BigDecimal price;

	  private Integer quantity;
	  



}
