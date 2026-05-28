package com.hospital.hospital_app.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.hospital.hospital_app.service.CustomUserDetailsServiceImpl;

import org.springframework.security.core.userdetails.UserDetails;

import java.io.IOException;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@Component
public class JwtFilter extends OncePerRequestFilter {

	@Autowired
	private final JwtService jwtService;
	@Autowired
	private final CustomUserDetailsServiceImpl uds;

	public JwtFilter(JwtService jwtService, CustomUserDetailsServiceImpl uds) {
		this.jwtService = jwtService;
		this.uds = uds;
	}

	@Override
	protected void doFilterInternal(HttpServletRequest request,
	                                HttpServletResponse response,
	                                FilterChain chain)
	        throws ServletException, IOException {

	    System.out.println("[JWT] Filter START " + request.getMethod() + " " + request.getRequestURI());

	    String authHeader = request.getHeader("Authorization");
	    if (authHeader == null) {
	        System.out.println("[JWT] No Authorization header present");
	        chain.doFilter(request, response);
	        return;
	    }
	    if (!authHeader.startsWith("Bearer ")) {
	        System.out.println("[JWT] Authorization header does not start with 'Bearer ' : " + authHeader);
	        chain.doFilter(request, response);
	        return;
	    }

	    String token = authHeader.substring(7);
	    String username = null;
	    try {
	        username = jwtService.extractUsername(token);
	        System.out.println("[JWT] Extracted username from token: " + username);
	    } catch (Exception e) {
	        System.out.println("[JWT] Failed to parse token: " + e.getMessage());
	        chain.doFilter(request, response);
	        return;
	    }

	    if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {
	        UserDetails userDetails = uds.loadUserByUsername(username);
	        System.out.println("[JWT] Loaded UserDetails: " + userDetails.getUsername());

	        if (jwtService.isValid(token, userDetails)) {
	            System.out.println("[JWT] Token is VALID for user=" + userDetails.getUsername()
	                    + " authorities=" + userDetails.getAuthorities());

	            UsernamePasswordAuthenticationToken auth =
	                    new UsernamePasswordAuthenticationToken(
	                            userDetails, null, userDetails.getAuthorities());
	            auth.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));

	            SecurityContext context = SecurityContextHolder.createEmptyContext();
	            context.setAuthentication(auth);
	            SecurityContextHolder.setContext(context);
	        } else {
	            System.out.println("[JWT] Token is INVALID for user=" + userDetails.getUsername());
	        }
	    } else {
	        System.out.println("[JWT] Skipping auth set: username=" + username
	                + ", existingAuth=" + SecurityContextHolder.getContext().getAuthentication());
	    }

	    chain.doFilter(request, response);
	    System.out.println("[JWT] Filter END " + request.getMethod() + " " + request.getRequestURI());
	}
}