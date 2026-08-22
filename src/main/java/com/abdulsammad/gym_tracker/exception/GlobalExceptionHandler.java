package com.abdulsammad.gym_tracker.exception;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.abdulsammad.gym_tracker.dto.LoginResponse;
import com.abdulsammad.gym_tracker.dto.RegisterResponse;
import com.abdulsammad.gym_tracker.dto.TaskOperationResponse;
import com.abdulsammad.gym_tracker.dto.TaskResponse;
import com.abdulsammad.gym_tracker.dto.ValidationErrorResponse;

@ControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(EmailAlreadyExistsException.class)
	public ResponseEntity<RegisterResponse> emailResponse(EmailAlreadyExistsException ex) {
		RegisterResponse response = new RegisterResponse();
		response.setSuccess(false);
		response.setMessage(ex.getMessage());
		response.setUser(null);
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
		
		return new ResponseEntity<>(validationErrors,HttpStatus.BAD_REQUEST);
	}
	@ExceptionHandler(InvalidCredentialsException.class)
	public ResponseEntity<LoginResponse> handleInvalidCredentialsException(InvalidCredentialsException ex){
		LoginResponse loginresponse = new LoginResponse();
		loginresponse.setSuccess(false);
		loginresponse.setMessage(ex.getMessage());
		loginresponse.setUser(null);
		return new ResponseEntity<> (loginresponse,HttpStatus.UNAUTHORIZED);
	}
	@ExceptionHandler(UserNotFoundException.class)
	public ResponseEntity<TaskOperationResponse> handleUserNotFound(UserNotFoundException ex){
		TaskOperationResponse taskresponse = new TaskOperationResponse();
		taskresponse.setSuccess(false);
		taskresponse.setMessage(ex.getMessage());
		taskresponse.setTask(null);
		return new ResponseEntity<> (taskresponse,HttpStatus.NOT_FOUND);	
	}
	@ExceptionHandler(TaskNotFoundException.class)
	public ResponseEntity<TaskOperationResponse> handleTaskNotFound(TaskNotFoundException ex){
		TaskOperationResponse taskresponse = new TaskOperationResponse();
		taskresponse.setSuccess(false);
		taskresponse.setMessage(ex.getMessage());
		taskresponse.setTask(null);
		return new ResponseEntity<> (taskresponse,HttpStatus.NOT_FOUND);
	}
	@ExceptionHandler(TaskAlreadyCompletedException.class)
	public ResponseEntity<TaskOperationResponse> handleTaskAlreadyExists(TaskAlreadyCompletedException ex){
		TaskOperationResponse taskresponse = new TaskOperationResponse();
		taskresponse.setSuccess(false);
		taskresponse.setMessage(ex.getMessage());
		taskresponse.setTask(null);
		return new ResponseEntity<> (taskresponse,HttpStatus.CONFLICT);
	}
	
	@ExceptionHandler(InvalidSortParameterException.class)
	public ResponseEntity<TaskOperationResponse> handleInvalidSorting(InvalidSortParameterException ex){
		TaskOperationResponse taskresponse = new TaskOperationResponse();
		taskresponse.setSuccess(false);
		taskresponse.setMessage(ex.getMessage());
		taskresponse.setTask(null);
		return new ResponseEntity<> (taskresponse,HttpStatus.BAD_REQUEST);
	}
	
}
