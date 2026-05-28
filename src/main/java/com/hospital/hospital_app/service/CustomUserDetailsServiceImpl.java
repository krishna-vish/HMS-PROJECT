package com.hospital.hospital_app.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.hospital.hospital_app.repository.UserRepository;
import com.hospital.hospital_app.security.CustomUserDetails;

@Service
public class CustomUserDetailsServiceImpl implements UserDetailsService,CustomUserDetailsService {

	@Autowired
	private UserRepository userRepository;
	
	
	public CustomUserDetailsServiceImpl(UserRepository userRepository) {
		super();
		this.userRepository = userRepository;
	}


	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

		return userRepository.findByUsername(username).map(CustomUserDetails::new)
				.orElseThrow(()-> new UsernameNotFoundException("User Not Found"));
	}

}
