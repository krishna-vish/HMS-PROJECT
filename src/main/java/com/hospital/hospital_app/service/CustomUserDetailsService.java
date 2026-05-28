package com.hospital.hospital_app.service;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

@Service
public interface CustomUserDetailsService {
	
	UserDetails loadUserByUsername(String username);

}
