package com.abdulsammad.gym_tracker.dto;



public class RegisterResponse {

	private boolean success;
	
	private String message;
	
	private UserResponse user;

	public boolean isSuccess() {
		return success;
	}

	public void setSuccess(boolean success) {
		this.success = success;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public UserResponse getUser() {
		return user;
	}

	public void setUser(UserResponse user) {
		this.user = user;
	}
	
	
}
