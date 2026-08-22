package com.abdulsammad.gym_tracker.security;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import com.abdulsammad.gym_tracker.entity.User;
import com.abdulsammad.gym_tracker.exception.UserNotFoundException;
import com.abdulsammad.gym_tracker.repository.UserRepository;



@Service
public class CurrentUserService {
	
	private final UserRepository userRepository;
	public CurrentUserService(UserRepository userRepository) {
		
	
		this.userRepository=userRepository;
		
	}
	public User getCurrentUser() {
		
		//WEE NEED TO USE THE SECURITYCONTEXTHOLDER TO retruve the Username
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		//retrive the user details from the db using the username
		User user = userRepository.findByEmail(authentication.getName())
                .orElseThrow(() -> new UserNotFoundException("User not found: " + authentication.getName()));
		
		return user;
		
	}
}
