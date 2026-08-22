package com.abdulsammad.gym_tracker.dto;

import jakarta.validation.constraints.NotBlank;

public class CreateTaskRequest {
	
	@NotBlank
	private String taskName;
	

	public String getTaskName() {
		return taskName;
	}

	public void setTaskName(String taskName) {
		this.taskName = taskName;
	}

}
