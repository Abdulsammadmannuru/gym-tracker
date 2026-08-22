package com.abdulsammad.gym_tracker.security;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import org.springframework.web.filter.OncePerRequestFilter;
import java.io.IOException;
//import io.jsonwebtoken.io.IOException;
//import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Service
public class JwtAuthenticationFilter extends OncePerRequestFilter {

	private final JwtService jwtService;
	private final CustomUserDetailsService customUserDetaislService;
	public JwtAuthenticationFilter(JwtService jwtService,CustomUserDetailsService customUserDetaislService) {
		this.jwtService = jwtService;
		this.customUserDetaislService=customUserDetaislService;
	}
	
	@Override
	protected void doFilterInternal(HttpServletRequest request,HttpServletResponse response,FilterChain filterChain)throws ServletException, IOException {
		
		String authHeader = request.getHeader("Authorization");
		
		if(authHeader == null || !authHeader.startsWith("Bearer")) {
			filterChain.doFilter(request, response);
			return;
		}
		
		String jwtToken = authHeader.substring(7);
		
		//extract Username
		String username = jwtService.extractUsername(jwtToken);
	
			
		///we need to check the user name is emptyexists or not and also we need to check username already stored in SecurityContextHonder or not.
		/// when it is empty object then we proceed to create a usernamePasswordAuthenticated Object and stotre it in the securityContextHolder
		if(username!=null && SecurityContextHolder.getContext().getAuthentication() == null) {
			UserDetails userdetails = customUserDetaislService.loadUserByUsername(username);
			//we need to check the jwt token is valid or not if it is valid we can create the authenticationObject
			if(jwtService.isTokenValid(jwtToken,userdetails)) {
				Authentication authToken = new UsernamePasswordAuthenticationToken(
						userdetails,
						null,
						userdetails.getAuthorities()
						);
				
				SecurityContextHolder.getContext().setAuthentication(authToken);
				
			}
		}
		
		filterChain.doFilter(request, response);
		
	}
	
}
