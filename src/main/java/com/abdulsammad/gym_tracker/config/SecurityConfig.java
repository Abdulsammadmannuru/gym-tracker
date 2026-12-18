package com.abdulsammad.gym_tracker.config;

import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.abdulsammad.gym_tracker.security.JwtAuthenticationFilter;

@Configuration
public class SecurityConfig {
	
	
	private final JwtAuthenticationFilter jwtAuthenticationFilter;
	private final CorrelationId correlationId;
	public SecurityConfig(JwtAuthenticationFilter jwtAuthenticationFilter,CorrelationId correlationId) {
		this.jwtAuthenticationFilter=jwtAuthenticationFilter;
		this.correlationId=correlationId;
	}

	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}
	
	@Bean
	public SecurityFilterChain securityFilterChain (HttpSecurity http) throws Exception {
		 http.authorizeHttpRequests(auth-> auth.requestMatchers("/api/users/register","/api/users/login","/actuator/health","/actuator/info")
				.permitAll()
				.anyRequest()
				.authenticated()
				)
		 .csrf(csrf->csrf.disable()) 
		 .formLogin(f->f.disable())
		 .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class)
		 .addFilterBefore(correlationId,JwtAuthenticationFilter.class);
		 return http.build();
		
	}
	
	@Bean
	public FilterRegistrationBean<CorrelationId> correlationFilterRegistration(
	        CorrelationId correlationId) {

	    FilterRegistrationBean<CorrelationId> registrationBean =
	            new FilterRegistrationBean<>();

	    registrationBean.setFilter(correlationId);
	    registrationBean.setEnabled(false);

	    return registrationBean;
	}
	
}
