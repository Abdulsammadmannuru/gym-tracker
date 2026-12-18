package com.abdulsammad.gym_tracker.config;

import java.io.IOException;
import java.util.UUID;

import org.slf4j.MDC;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class CorrelationId  extends OncePerRequestFilter  {
	
	@Override
	protected void doFilterInternal(
			HttpServletRequest request,
			HttpServletResponse response,
			FilterChain filterChain
			) throws ServletException,IOException {
		
		//I want a Unque UUID which is useful for giving 
		String requestId = UUID.randomUUID().toString();
		
		MDC.put("requestId",requestId);
		
		response.setHeader("X-RequestId-ID", requestId);
		
		try {
			filterChain.doFilter(request, response);
			
		}finally {
			MDC.remove(requestId);
		}
		
	}

}
