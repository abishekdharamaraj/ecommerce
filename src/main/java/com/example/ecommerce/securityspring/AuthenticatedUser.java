package com.example.ecommerce.securityspring;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

@Component
public class AuthenticatedUser {
	
	public String user() {
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		
		return auth.getName();
	}

}
