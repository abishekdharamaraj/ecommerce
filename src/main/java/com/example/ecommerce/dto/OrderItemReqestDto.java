package com.example.ecommerce.dto;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;



public class OrderItemReqestDto {
	
	  public OrderItemReqestDto() {
		super();
	}

	  public OrderItemReqestDto(List<String> product, Integer quantity, BigDecimal price) {
		super();
		this.product = product;
		this.quantity = quantity;
		this.price = price;
	}

	  public List<String> getProduct() {
		return product;
	}

	public void setProduct(List<String> product) {
		this.product = product;
	}

	public Integer getQuantity() {
		return quantity;
	}

	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}

	public BigDecimal getPrice() {
		return price;
	}

	public void setPrice(BigDecimal price) {
		this.price = price;
	}

	  private List<String> product = new ArrayList<>();
	  
	  private Integer quantity;
	  
	  private BigDecimal price;
	  
	  
	  
	  


}
