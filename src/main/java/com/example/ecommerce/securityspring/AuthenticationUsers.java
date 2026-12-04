package com.example.ecommerce.securityspring;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

@Component
public class AuthenticationUsers {
	
	public String user() {
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		
		if(auth == null) {
			throw new RuntimeException("Authentication Failed");
		}
		
		String email = auth.getName();
		
		return email;
	}

}
