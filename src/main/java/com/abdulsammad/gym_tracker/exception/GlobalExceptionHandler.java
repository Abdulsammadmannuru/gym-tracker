package com.abdulsammad.gym_tracker.exception;

import java.time.Instant;
import java.util.HashMap;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.abdulsammad.gym_tracker.dto.ApiError;
import com.abdulsammad.gym_tracker.dto.LoginResponse;
import com.abdulsammad.gym_tracker.dto.RegisterResponse;
import com.abdulsammad.gym_tracker.dto.TaskOperationResponse;
import com.abdulsammad.gym_tracker.dto.TaskResponse;
import com.abdulsammad.gym_tracker.dto.ValidationErrorResponse;

import jakarta.servlet.http.HttpServletRequest;

@ControllerAdvice
public class GlobalExceptionHandler {
		private static final Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);

	@ExceptionHandler(EmailAlreadyExistsException.class)
	public ResponseEntity<ApiError> emailResponse(HttpServletRequest request, EmailAlreadyExistsException ex) {
		ApiError response = new ApiError(Instant.now(),
				"CONFLICT",HttpStatus.CONFLICT.value(), 
				"Email_Already_Exist", false, ex.getMessage(),
				request.getRequestURI());
		logger.warn("Registration Failed : {}",ex.getMessage());
		
		
		return new ResponseEntity<>(response,HttpStatus.CONFLICT);
		
	
		//return  ResponseEntity.status(HttpStatus.CONFLICT).body(response)
		
	}
	
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<ValidationErrorResponse> handleValidationErrors(MethodArgumentNotValidException ex){
		ValidationErrorResponse validationErrors = new ValidationErrorResponse();
		Map<String,String> errors = new HashMap<>();
		
		for(FieldError error: ex.getBindingResult().getFieldErrors()) {
			error.getField();
			error.getDefaultMessage();
			errors.put(error.getField(), error.getDefaultMessage());
		}
		
		validationErrors.setSuccess(false);
		validationErrors.setMessage("validation failed");
		validationErrors.setErrors(errors);
		
		logger.warn("Validation Failed {}",validationErrors );
		return new ResponseEntity<>(validationErrors,HttpStatus.BAD_REQUEST);
	}
	@ExceptionHandler(InvalidCredentialsException.class)
	public ResponseEntity<ApiError> handleInvalidCredentialsException(HttpServletRequest request,InvalidCredentialsException ex){
		ApiError loginresponse = new ApiError(Instant.now(),
				"UNAUTHORIZED",HttpStatus.UNAUTHORIZED.value(), 
				"Invalid_Credentials", false, ex.getMessage(),
				request.getRequestURI());
		logger.warn("Login Failed {}",loginresponse);
		return new ResponseEntity<> (loginresponse,HttpStatus.UNAUTHORIZED);
	}
	@ExceptionHandler(UserNotFoundException.class)
	public ResponseEntity<ApiError> handleUserNotFound(HttpServletRequest request,UserNotFoundException ex){
		ApiError taskresponse = new ApiError(Instant.now(),
				"NOT_FOUND",HttpStatus.NOT_FOUND.value(), 
				"User_Not_Found", false, ex.getMessage(),
				request.getRequestURI());
		logger.warn("User NOT FOUND Apllication  Failed {}",taskresponse);
		return new ResponseEntity<> (taskresponse,HttpStatus.NOT_FOUND);	
	}
	@ExceptionHandler(TaskNotFoundException.class)
	public ResponseEntity<ApiError> handleTaskNotFound(HttpServletRequest request,TaskNotFoundException ex){
		ApiError taskresponse = new ApiError(Instant.now(),
				"NOT_FOUND",HttpStatus.NOT_FOUND.value(), 
				"Task_Not_Found", false, ex.getMessage(),
				request.getRequestURI());
		logger.warn("Task NOT FOUND Application Failed ");
		return new ResponseEntity<> (taskresponse,HttpStatus.NOT_FOUND);
	}
	@ExceptionHandler(TaskAlreadyCompletedException.class)
	public ResponseEntity<ApiError> handleTaskAlreadyExists(HttpServletRequest request,TaskAlreadyCompletedException ex){
		ApiError taskresponse = new ApiError(Instant.now(),
				"CONFLICT",HttpStatus.CONFLICT.value(), 
				"Task_Already_Exist", false, ex.getMessage(),
				request.getRequestURI());
		logger.warn("Task Already Exist Application Failed {}",taskresponse);
		return new ResponseEntity<> (taskresponse,HttpStatus.CONFLICT);
	}
	
	@ExceptionHandler(InvalidSortParameterException.class)
	public ResponseEntity<ApiError> handleInvalidSorting(HttpServletRequest request,InvalidSortParameterException ex){
		ApiError taskresponse = new ApiError(Instant.now(),
				"BAD_REQUEST",HttpStatus.BAD_REQUEST.value(), 
				"Invalid_Sorting", false, ex.getMessage(),
				request.getRequestURI());
		 logger.warn("Invalid Sort Parameters {}" , taskresponse);
		return new ResponseEntity<> (taskresponse,HttpStatus.BAD_REQUEST);
	}
	@ExceptionHandler(InvalidPaginationParameterException.class)
	public ResponseEntity<ApiError> handleInvalidpaginationParameter(HttpServletRequest request,InvalidPaginationParameterException ex){
		ApiError taskresponse = new ApiError(Instant.now(),
				"BAD_REQUEST",HttpStatus.BAD_REQUEST.value(), 
				"Invalid_Pagination_Parameter", false, ex.getMessage(),
				request.getRequestURI());
		 logger.warn("Invalid Pagination Parameter {}",taskresponse);
		return new ResponseEntity<> (taskresponse,HttpStatus.BAD_REQUEST);
	}
	
	@ExceptionHandler(Exception.class)
	public ResponseEntity<ApiError> handleUnexpectedError(HttpServletRequest request, Exception ex){
		ApiError unexceptedErrorResponse = new ApiError(Instant.now(),
				"INTER_SERVER_ERROR",HttpStatus.INTERNAL_SERVER_ERROR.value(), 
				"An unexpected error occurred. Please try again later.", false, "An unexpected error occurred. Please try again later.",
				request.getRequestURI());
		logger.error("Unexpected Application Error ",ex);
			
		return new ResponseEntity<> (unexceptedErrorResponse,HttpStatus.INTERNAL_SERVER_ERROR);
	}
}
