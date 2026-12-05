package com.example.ecommerce.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.ecommerce.dto.OrderItemResponseDto;
import com.example.ecommerce.dto.OrderRequestDto;
import com.example.ecommerce.dto.OrderResponseDto;
import com.example.ecommerce.entity.Cart;
import com.example.ecommerce.entity.CartItem;
import com.example.ecommerce.entity.Order;
import com.example.ecommerce.entity.OrderItem;
import com.example.ecommerce.entity.Userentity;
import com.example.ecommerce.excepton.UserNotFoundException;
import com.example.ecommerce.repository.CartItemRepository;
import com.example.ecommerce.repository.CartRepository;
import com.example.ecommerce.repository.OrderItemRepository;
import com.example.ecommerce.repository.OrderRepository;
import com.example.ecommerce.repository.UserReository;
import com.example.ecommerce.securityspring.AuthenticationUsers;
import com.example.ecommerce.service.impl.Orderimp;

@Service
public class Orderservice implements Orderimp{
	
	@Autowired
	private AuthenticationUsers userss;
	
	@Autowired
	private OrderRepository orderrepository;
	
	@Autowired
	private UserReository userrepo;
	
	@Autowired
	private CartRepository cartrepo;
	
	@Autowired
	private CartItemRepository cartitemrepo;
	
	@Autowired
	private OrderItemRepository orderitem;
	


	@Override
	@Transactional
	public void moveorders(OrderRequestDto dto) {
		
		String Email = userss.user();
		System.out.println(Email);
		
		Userentity user =  userrepo.findByEmail(Email).orElseThrow(()-> new UserNotFoundException("User Not Found"));
		System.out.println(user);
		
//		Order orders = orderrepository.findByUser(user).orElseThrow(()-> new UserNotFoundException("User Not Found"));
		
		Cart cart = cartrepo.findByUser(user).orElseThrow(()-> new UserNotFoundException("Cart User Not Found"));
		
		List<CartItem> cartitem =  cartitemrepo.findByCart(cart);
		
		
		Order order = new Order();
		order.setUser(user);
		order.setShippingAddress(dto.getShippingAddress());
		order.setPaymentMethod(dto.getPaymentMethod());
		order.setOrderStatus(dto.getOrderStatus());
		List<OrderItem> orderitems = cartitem.stream()
                .map(items -> {
               	 OrderItem or = new OrderItem();
               	 or.setProduct(items.getProduct());
               	 or.setPrice(items.getPrice());
               	 or.setQuantity(items.getQuantity());
               	 or.setOrder(order);
               	 
               	 return or;
                })
                .toList();
		order.setOrderItems(orderitems);
		order.setTotalAmount(cart.getTotal());
	    Order saved =orderrepository.save(order);
		
		
		
	}

	@Override
	public void updateorders(OrderRequestDto dto, Long id) {
		String Email = userss.user();
		Userentity user =  userrepo.findByEmail(Email).orElseThrow(()-> new UserNotFoundException("User Not Found"));
		
		if(id == null) {
			throw new RuntimeException("given id not valid");
			
		}
		
		Order order = orderrepository.findByOrderIdAndUser(id, user).orElseThrow(()-> new UserNotFoundException("User Not Found"));
		
		
		order.setShippingAddress(dto.getShippingAddress());
		order.setPaymentMethod(dto.getPaymentMethod());
		orderrepository.save(order);
		
	}
	

	@Override
	public OrderResponseDto getorders() {
		String Email = userss.user();
		Userentity user =  userrepo.findByEmail(Email).orElseThrow(()-> new UserNotFoundException("User Not Found"));
		Order order = orderrepository.findByUser(user).orElseThrow(() -> new RuntimeException("Order Not Found"));
		List<OrderItem>orderitema = orderitem.findByOrder(order);
		
		
		
		OrderResponseDto dto = new OrderResponseDto();
		
		dto.setShippingAddress(order.getShippingAddress());
		dto.setPaymentMethod(order.getPaymentMethod());
		dto.setTotalAmount(order.getTotalAmount());
		dto.setOrderDate(order.getOrderDate());
		
		List <OrderItemResponseDto> tmdtos = orderitema.stream()
				                                        .map(orders -> {
				                                        	OrderItemResponseDto dtoss = new OrderItemResponseDto();
				                                        	dtoss.setProduct(orders.getProduct().getName());
				                                        	dtoss.setPrice(orders.getPrice());
				                                        	dtoss.setQuantity(orders.getQuantity());
				                                        	
				                                        	
				                                        	return dtoss;
				                                        	
				                                        		
				                                        		
				                                        }).toList();
		
		dto.setOrderItems(tmdtos);
		
		return dto;
	}
	
	

}
