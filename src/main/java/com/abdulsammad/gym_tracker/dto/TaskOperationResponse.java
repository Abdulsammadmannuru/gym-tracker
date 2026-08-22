package com.abdulsammad.gym_tracker.dto;

public class TaskOperationResponse {

	private boolean success;
	private String message;
	private TaskResponse task;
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
	public TaskResponse getTask() {
		return task;
	}
	public void setTask(TaskResponse task) {
		this.task = task;
	}
	
}
