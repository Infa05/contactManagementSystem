package com.solverminds.nova.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import com.solverminds.nova.security.JwtUtil;
@RestController
@RequestMapping("/api/auth")
public class AuthController {
	 private static final Logger logger = LoggerFactory.getLogger(AuthController.class);
	    private final JwtUtil jwtUtil;

	    public AuthController(JwtUtil jwtUtil){
	        this.jwtUtil = jwtUtil;
	    }

	    @PostMapping("/login")
	    public ResponseEntity<?> login(@RequestParam String username, @RequestParam String password, @RequestParam String role){
	        // For demo, accept any username/password
	        logger.info("Login attempt for user: {}", username);
	        String token = jwtUtil.generateToken(username, role);
	        return ResponseEntity.ok("Bearer " + token);
	    }

}
