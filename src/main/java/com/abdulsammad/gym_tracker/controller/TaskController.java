package com.abdulsammad.gym_tracker.controller;


import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.abdulsammad.gym_tracker.dto.CreateTaskRequest;
import com.abdulsammad.gym_tracker.dto.TaskOperationResponse;
import com.abdulsammad.gym_tracker.dto.TaskResponse;
import com.abdulsammad.gym_tracker.dto.UpdateTaskRequest;
import com.abdulsammad.gym_tracker.entity.TaskStatus;
import com.abdulsammad.gym_tracker.entity.User;
import com.abdulsammad.gym_tracker.security.CurrentUserService;
import com.abdulsammad.gym_tracker.service.TaskService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("api/tasks")
public class TaskController {
	private static final Logger logger = LoggerFactory.getLogger(TaskController.class);
	private final TaskService taskservice;
	private final CurrentUserService currentUserService;
	
	public TaskController(TaskService taskservice,CurrentUserService currentUserService) {
		this.taskservice = taskservice;
		this.currentUserService=currentUserService;
	}
	
	//this method is used for getting deatils from the user to cretre a task 
	@PostMapping()
	public TaskOperationResponse createTask(@Valid @RequestBody CreateTaskRequest request) {
		logger.info("Task Creation Request Recived");
		return taskservice.createtask(request);
	}
	
	@GetMapping("user")
	public List<TaskResponse> gettasks(){
		User user = currentUserService.getCurrentUser();
		logger.info("Tasks Retrival Request Recived");
		return taskservice.getTasksbyUser(user.getId());
	}
	
	@GetMapping("task/{taskid}") //working after using the helper class in the service 
	public TaskResponse gettaskbyid(@PathVariable Long taskid) {
		logger.info("Task Retrival Request Recived");
		return taskservice.getTaskById(taskid);
	}
	
	@PatchMapping("task/{taskid}/complete")//complete working after using the helper class in the service
	public TaskResponse taskComplete(@PathVariable Long taskid) {
		logger.info("Task Completion request recived");
		return taskservice.changeToComplete(taskid);
	}
	
	@DeleteMapping("task/{taskid}")//complete working after using the helper class in the service
	public TaskOperationResponse deleteTask(@PathVariable Long taskid) {
		logger.info("Task Deleetion Request recived");
		return taskservice.deleteTaskById(taskid);
	}
	
	@PatchMapping("/{taskId}")//complte working after using the helper class in the service
	public TaskResponse updateTaskName(@PathVariable Long taskId,@Valid @RequestBody UpdateTaskRequest request) {
		logger.info("Update taskName Request recived");
		return taskservice.updateTaskName(taskId,request);
	}
	@GetMapping("/user/completed")
	public List<TaskResponse> getCompletedTask() {
		User user = currentUserService.getCurrentUser();
		logger.info("All Completed Task Retrival Request Recived");
		return taskservice.getCompltedTasks(user.getId());
	}
	@GetMapping("/user/pending")
	public List<TaskResponse> getPendingTask() {
		User user = currentUserService.getCurrentUser();
		logger.info("All Pending Tasks Retrival Request recived");
		return taskservice.getPendingTasks(user.getId());
	}
	
	@GetMapping("/usertask")
	public Page<TaskResponse> getTasks(
			
			@RequestParam(defaultValue = "0") int page,
		    @RequestParam(defaultValue = "10") int size,
		    @RequestParam(defaultValue = "createdAt,desc")String sort,
		    @RequestParam(required = false) String search
			)
	{
		User user = currentUserService.getCurrentUser();
		logger.info("All tasks with Search option Request Recived");
		return taskservice.getTasks(user.getId(), page,size,sort,search);
		
	}
}
