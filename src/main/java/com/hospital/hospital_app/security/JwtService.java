package com.hospital.hospital_app.security;

import io.jsonwebtoken.*;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import com.hospital.hospital_app.entity.User;

import java.security.Key;
import java.time.Duration;
import java.util.Date;

@Service
public class JwtService {

	@Value("${app.jwt.secret}")
	private String secretBase64;

	@Value("${app.jwt.expiryMs}")
	private long expiryMs = 86400000;

	private Key getSigningKey() {
		return Keys.hmacShaKeyFor(Decoders.BASE64.decode(secretBase64));
	}

	public String generateToken(UserDetails user) {
		return Jwts.builder().setSubject(user.getUsername()).setIssuedAt(new Date())
				.setExpiration(new Date(System.currentTimeMillis() + expiryMs))
				.signWith(getSigningKey(), SignatureAlgorithm.HS256).compact();
	}

	public String extractUsername(String token) {
		return extractClaims(token).getSubject();
	}

	public boolean isValid(String token, UserDetails userDetails) {
		final String username = extractUsername(token);
		return (username.equals(userDetails.getUsername()) && !isTokenExpired(token));
	}

	private boolean isTokenExpired(String token) {
		return extractExpiration(token).before(new Date());
	}

	private Date extractExpiration(String token) {
		return extractClaims(token).getExpiration();
	}

	private Claims extractClaims(String token) {
		return Jwts.parserBuilder()

				.setSigningKey(getSigningKey()) 

				.setAllowedClockSkewSeconds(60) 
				.build()

				.parseClaimsJws(token).getBody();

	}

}