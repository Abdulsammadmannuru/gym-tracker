package com.abdulsammad.gym_tracker.service;

import java.time.LocalDateTime;

import java.util.Optional;

import org.slf4j.LoggerFactory;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.abdulsammad.gym_tracker.dto.LoginRequest;
import com.abdulsammad.gym_tracker.dto.LoginResponse;
import com.abdulsammad.gym_tracker.dto.RegisterRequest;
import com.abdulsammad.gym_tracker.dto.RegisterResponse;
import com.abdulsammad.gym_tracker.dto.UserResponse;
import com.abdulsammad.gym_tracker.entity.User;
import com.abdulsammad.gym_tracker.exception.EmailAlreadyExistsException;
import com.abdulsammad.gym_tracker.exception.InvalidCredentialsException;
import com.abdulsammad.gym_tracker.repository.UserRepository;
import com.abdulsammad.gym_tracker.security.JwtService;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
@Service
public class UserService {
	
	private static final Logger logger = LoggerFactory.getLogger(UserService.class);
	private final JwtService jwtservice;
	private final UserRepository userRepository;
	private final PasswordEncoder passwordEncoder;
	public UserService(UserRepository userRepository,PasswordEncoder passwordEncoder,JwtService jwtservice) {
		this.userRepository=userRepository;
		this.passwordEncoder=passwordEncoder;
		this.jwtservice=jwtservice;
	}
	
	public RegisterResponse registerUser(RegisterRequest request) {
		User user = new User(); //created to instantiate user enity to store the values from the front end 
		if(userRepository.existsByEmail(request.getEmail())) {
			throw new EmailAlreadyExistsException("Email already exists"); //verifing the email exist or not if exixt it will stop the excution and throw a error
		}
			//here i am just converting the DTO to Entity(seriliazation)
			 user.setName(request.getName());
			 user.setAge(request.getAge());
			 user.setEmail(request.getEmail());
			 user.setWeight(request.getWeight());
			 user.setHeight(request.getHeight());
			 user.setPassword(passwordEncoder.encode(request.getPassword()));
			 user.setCreatedAt(LocalDateTime.now());
			//save is used to insert the fields in db (used from repository
		User savedUser = userRepository.save(user);
	
		//creating the Userresponse object
		UserResponse userResponse = new UserResponse();
		//converting the Entity into userresponse DTO
		userResponse.setId(savedUser.getId());
		userResponse.setName(savedUser.getName());
		userResponse.setEmail(savedUser.getEmail());
		userResponse.setAge(savedUser.getAge());
		userResponse.setHeight(savedUser.getHeight());
		userResponse.setWeight(savedUser.getWeight());
		userResponse.setCreatedAt(savedUser.getCreatedAt());
		
		//creting the registerResponse object
		RegisterResponse registerResponse = new RegisterResponse();
		//adding registerresponse information
		registerResponse.setSuccess(true);
		registerResponse.setMessage("Welcome to GYM-Tracker community "+userResponse.getName());
		registerResponse.setUser(userResponse);
		logger.info("Registration Successful {}",userResponse.getName());
		return registerResponse;
	}
	
	public LoginResponse loginUser(LoginRequest loginrequest){
		LoginResponse loginResponse = new LoginResponse();
		UserResponse userresponse = new UserResponse();
		//taking email and password from the user .technically it is taking from the payload
		String email = loginrequest.getEmail();
		String password = loginrequest.getPassword();
		//fetching the user data from the database using JPA method 
		Optional<User> userByEmail = userRepository.findByEmail(email);
		//User user = userRepository.findByEmail(email).orElseThrow(()-> new InvalidCredentialsException("Invalid Credentials"));
		if(userByEmail==null) {
			throw new InvalidCredentialsException("Invalid Credentials");
		}
		
		User user = userByEmail.get();
		
		
		if(passwordEncoder.matches(password,user.getPassword())) {
			
			//if password also matches then we are going to genrate the Jwt token wing the jwtservice.generatetoken method which we impltemented.
			String token = jwtservice.generateJwtToken(user);
			userresponse.setName(user.getName());
			userresponse.setAge(user.getAge());
			userresponse.setEmail(user.getEmail());
			userresponse.setId(user.getId());
			userresponse.setWeight(user.getWeight());
			userresponse.setHeight(user.getHeight());
			userresponse.setCreatedAt(user.getCreatedAt());
		
			
			loginResponse.setMessage("Login Success..."+ "Welcome Back "+user.getName());
			loginResponse.setSuccess(true);
			loginResponse.setUser(userresponse);
			loginResponse.setToken(token);
			
			logger.info("Login Successful {}", user.getName());
		}else {
			throw new InvalidCredentialsException("Invalid Credentials");
		}
		return loginResponse;
		
	}
}
