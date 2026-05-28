package com.hospital.hospital_app.controller;

import com.hospital.hospital_app.dto.AuthResponse;
import com.hospital.hospital_app.dto.LoginRequest;
import com.hospital.hospital_app.dto.RegisterRequest;
import com.hospital.hospital_app.entity.User;
import com.hospital.hospital_app.repository.UserRepository;
import com.hospital.hospital_app.security.JwtService;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.*;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:5173")
public class AuthController {
	
	@Autowired
    private  UserRepository userRepo;
	@Autowired
	private  PasswordEncoder encoder;
    @Autowired
	private  AuthenticationManager authManager;
	@Autowired
	private  JwtService jwtService;

	public AuthController(){
		
	}
	
    public AuthController(UserRepository userRepo, PasswordEncoder encoder,
                          AuthenticationManager authManager, JwtService jwtService) {
        this.userRepo = userRepo;
        this.encoder = encoder;
        this.authManager = authManager;
        this.jwtService = jwtService;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@Valid @RequestBody RegisterRequest req) {
        if (userRepo.findByUsername(req.getUsername()).isPresent()) {
            return ResponseEntity.badRequest().body("Username already exists");
        }
        User u = new User();
        u.setUsername(req.getUsername());
        u.setPassword(encoder.encode(req.getPassword()));
        u.setRole(req.getRole());
        userRepo.save(u);
        return ResponseEntity.ok("Registered successfully");
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest req) {
        Authentication auth = authManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        req.getUsername(),
                        req.getPassword()
                )
        );

        UserDetails principal = (UserDetails) auth.getPrincipal();
        String token = jwtService.generateToken(principal);

        String role = principal.getAuthorities()
                .stream()
                .findFirst()
                .get()
                .getAuthority();   

        return ResponseEntity.ok(new AuthResponse(token, role));
    }
}