package com.abdulsammad.gym_tracker.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.abdulsammad.gym_tracker.dto.LoginRequest;
import com.abdulsammad.gym_tracker.dto.LoginResponse;
import com.abdulsammad.gym_tracker.dto.RegisterRequest;
import com.abdulsammad.gym_tracker.dto.RegisterResponse;
import com.abdulsammad.gym_tracker.exception.GlobalExceptionHandler;
import com.abdulsammad.gym_tracker.service.UserService;

import jakarta.validation.Valid;



@RestController
@RequestMapping("/api/users")
public class UserController {
	private static final Logger logger = LoggerFactory.getLogger(UserController.class);
	private final UserService userService; 
	
	public  UserController( UserService userService) {
		this.userService = userService;
	}
	
	
	@PostMapping("/register")
	public RegisterResponse userRegister(@Valid @RequestBody RegisterRequest request) {
	logger.info("Registration Request recived {}",request.getEmail());
		return userService.registerUser(request);
	}
	
	@PostMapping("/login")
	public LoginResponse userLogin(@Valid @RequestBody LoginRequest request) {
		logger.info("Login Request recived {}",request.getEmail());
		return userService.loginUser(request);
	}
}
