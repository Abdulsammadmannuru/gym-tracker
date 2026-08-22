package com.abdulsammad.gym_tracker.exception;

public class TaskAlreadyCompletedException extends RuntimeException {

	public TaskAlreadyCompletedException(String message) {
		super(message);
	}
}
