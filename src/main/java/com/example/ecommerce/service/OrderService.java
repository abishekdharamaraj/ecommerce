package com.example.ecommerce.service;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.ecommerce.dto.OrderRequestDto;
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
import com.example.ecommerce.securityspring.AuthenticatedUser;
import com.example.ecommerce.service.impl.OrderServiceImpl;

import jakarta.transaction.Transactional;

@Service
public class OrderService implements OrderServiceImpl{
	
	@Autowired
	private OrderRepository orderrepo;
	
	@Autowired
	private OrderItemRepository orderitemrepo;
	
	@Autowired
	private UserReository userrepo;
	
	@Autowired
	private AuthenticatedUser auth;
	
	@Autowired
	private CartRepository cartrepo;
	
	@Autowired
	private CartItemRepository cartitemrepo;

	@Override
	@Transactional
	public void addorder(OrderRequestDto dto) {
		
		String Email = auth.user();
		Userentity users = userrepo.findByEmail(Email).orElseThrow(() -> new UserNotFoundException("No User Found"));
		Order order = new Order();
		Cart cart = cartrepo.findByUser(users).orElseThrow(() -> new UserNotFoundException("No User Found"));
		BigDecimal total = cart.getTotal();
		order.setOrderStatus(dto.getOrderStatus());
		order.setUser(users);
		order.setPaymentMethod(dto.getPaymentMethod());
		order.setShippingAddress(dto.getShippingAddress());
		List<CartItem> cartitems =cartitemrepo.findByCart(cart);
		
		if(cartitems.isEmpty()) {
			throw new RuntimeException("Not Founds");
			
		}
		
		List<OrderItem> orderitem = cartitems.stream()
				                             .map(item -> {
				                            	 
				                            	 OrderItem orders = new OrderItem();
				                            	 orders.setProduct(item.getProduct());
				                            	 orders.setPrice(item.getPrice());
				                            	 orders.setQuantity(item.getQuantity());
				                            	 orders.setOrder(order);
				                            	 
				                            	 return orders;
				                            	 
				                             }).toList();
		
		order.setOrderItems(orderitem);
		order.setTotalAmount(total);
		
		orderrepo.save(order);
		
		
		
		
		
	}

}
