package com.hospital.hospital_app.config;

import com.hospital.hospital_app.security.JwtFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.Arrays;

@Configuration
@EnableMethodSecurity
public class SecurityConfig {

	private final JwtFilter jwtAuthFilter;

	public SecurityConfig(JwtFilter jwtAuthFilter) {
		this.jwtAuthFilter = jwtAuthFilter;
	}

	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
		http.cors(cors -> cors.configurationSource(corsConfigurationSource())).csrf(csrf -> csrf.disable())
				.headers(h -> h.frameOptions(f -> f.disable()))
				.authorizeHttpRequests(auth -> auth.antMatchers(HttpMethod.OPTIONS, "/**").permitAll()

						.antMatchers("/api/auth/**", "/h2-console/**").permitAll()
						.antMatchers(HttpMethod.GET, "/api/patients/mine").hasRole("PATIENT")
						// .antMatchers(HttpMethod.GET,
						// "/api/patients/**").permitAll()
						.antMatchers(HttpMethod.GET, "/api/appointments/mine").hasRole("DOCTOR")
						.antMatchers(HttpMethod.GET, "/api/doctors/**").permitAll()
						.antMatchers(HttpMethod.GET, "/api/patients").permitAll()
						.antMatchers(HttpMethod.GET, "/api/appointments/**").permitAll()

						.antMatchers(HttpMethod.DELETE, "/api/doctors/**").permitAll()
						.antMatchers(HttpMethod.DELETE, "/api/patients/**").permitAll()
						.antMatchers(HttpMethod.DELETE, "/api/appointments/**").permitAll()

						.antMatchers(HttpMethod.PATCH, "/api/doctors/**").hasRole("ADMIN")

						.antMatchers(HttpMethod.POST, "/api/patients").hasRole("PATIENT")
						.antMatchers(HttpMethod.POST, "/api/doctors").permitAll()
						.antMatchers(HttpMethod.POST, "/api/appointments").permitAll()

						.anyRequest().authenticated())
				.addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class);

		return http.build();
	}

	@Bean
	public CorsConfigurationSource corsConfigurationSource() {
		CorsConfiguration cfg = new CorsConfiguration();
		cfg.setAllowedOrigins(Arrays.asList("http://localhost:5173"));
		cfg.setAllowedMethods(Arrays.asList("GET", "POST", "PUT", "DELETE", "PATCH", "OPTIONS"));
		cfg.setAllowedHeaders(Arrays.asList("Authorization", "Content-Type"));
		cfg.setExposedHeaders(Arrays.asList("Authorization"));
		cfg.setAllowCredentials(true);

		UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
		source.registerCorsConfiguration("/**", cfg);
		return source;
	}

	@Bean
	public AuthenticationManager authenticationManager(AuthenticationConfiguration cfg) throws Exception {
		return cfg.getAuthenticationManager();
	}

	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}
}