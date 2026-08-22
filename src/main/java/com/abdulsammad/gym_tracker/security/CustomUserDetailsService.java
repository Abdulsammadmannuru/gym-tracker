package com.abdulsammad.gym_tracker.security;

import org.springframework.security.core.userdetails.UserDetails;

import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.abdulsammad.gym_tracker.entity.User;
import com.abdulsammad.gym_tracker.exception.UserNotFoundException;
import com.abdulsammad.gym_tracker.repository.UserRepository;

import java.util.Collections;

@Service
public class CustomUserDetailsService implements UserDetailsService{
	
	private final UserRepository userRepository;
	
	public CustomUserDetailsService(UserRepository userRepository) {
		this.userRepository=userRepository;
	}

	@Override
	public UserDetails loadUserByUsername(String username) {
        User user = userRepository.findByEmail(username)
                .orElseThrow(() -> new UsernameNotFoundException("UserName not found: " + username));
        //i need to convert the user entity into userdetails becuase we are returing the UserDetails not User
        return org.springframework.security.core.userdetails.User
        		.builder()
        		.password(user.getPassword())
        		.username(user.getEmail())
        		.authorities(Collections.emptyList())
        		.build();
    }
	
	
}
