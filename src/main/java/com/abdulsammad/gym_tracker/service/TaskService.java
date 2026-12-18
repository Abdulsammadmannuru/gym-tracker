package com.abdulsammad.gym_tracker.service;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;

import java.time.LocalDateTime;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;

import com.abdulsammad.gym_tracker.dto.CreateTaskRequest;
import com.abdulsammad.gym_tracker.dto.TaskOperationResponse;
import com.abdulsammad.gym_tracker.dto.TaskResponse;
import com.abdulsammad.gym_tracker.dto.UpdateTaskRequest;
import com.abdulsammad.gym_tracker.entity.Task;
import com.abdulsammad.gym_tracker.entity.TaskStatus;
import com.abdulsammad.gym_tracker.entity.User;
import com.abdulsammad.gym_tracker.exception.InvalidSortParameterException;
import com.abdulsammad.gym_tracker.exception.TaskAlreadyCompletedException;
import com.abdulsammad.gym_tracker.exception.TaskNotFoundException;
import com.abdulsammad.gym_tracker.exception.UserNotFoundException;
import com.abdulsammad.gym_tracker.repository.TaskRepository;
import com.abdulsammad.gym_tracker.repository.UserRepository;
import com.abdulsammad.gym_tracker.security.CurrentUserService;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class TaskService {
	
	private Logger logger = LoggerFactory.getLogger(TaskService.class);
    private final UserRepository userrepository;
	private final TaskRepository taskrepository;
	private final CurrentUserService currentUserService;
	public TaskService(TaskRepository taskrepository,UserRepository userrepository,CurrentUserService currentUserService) {
		this.taskrepository = taskrepository;
		this.userrepository = userrepository;
		this.currentUserService=currentUserService;
	}
	
	
	private TaskResponse mapToTaskResponse(Task task) {
		TaskResponse taskresponse = new TaskResponse();
		taskresponse.setId(task.getId());
		taskresponse.setStatus(task.getStatus());
		taskresponse.setCreatedAt(task.getCreatedAt());
		taskresponse.setTaskName(task.getTaskName());
		
		return taskresponse;
	}
	
	
	
	public TaskOperationResponse createtask(CreateTaskRequest taskrequest) {
		
		TaskOperationResponse taskoperationresponse = new TaskOperationResponse();
		
		Task task = new Task();
		User userid = currentUserService.getCurrentUser();
		//checking and verifying the user deails exist or not if there we can saved the user under user varibale if not we will throw exception
		User user = userrepository.findById(userid.getId())
					.orElseThrow(()-> new UserNotFoundException("User Not Found"));
		
		//if user is exixsts then we will set the taskentity details from the request, here status is defualt by pending
		task.setStatus(TaskStatus.PENDING);
		task.setTaskName(taskrequest.getTaskName());
		task.setCreatedAt(LocalDateTime.now());
		task.setUser(user);
		//we are saving the data into the data base.
		Task savedTask = taskrepository.save(task);
		
		logger.info("Task created successfully and Task id {}" ,savedTask.getId() );
		//we need to seting the Task details here just taking from the DB after save it eill store from there we will get
//		taskresponse.setId(savedTask.getId());
//		taskresponse.setCreatedAt(savedTask.getCreatedAt());
//		taskresponse.setStatus(savedTask.getStatus());
//		taskresponse.setTaskName(savedTask.getTaskName());
//		
		
		mapToTaskResponse(savedTask);
		//this object we are going to display to the user so we are just setting the details from the above objects.
		taskoperationresponse.setSuccess(true);
		taskoperationresponse.setMessage("Task created successfully");
		taskoperationresponse.setTask(mapToTaskResponse(savedTask));
		
		return taskoperationresponse;
	}
	
	public List<TaskResponse> getTasksbyUser(Long userId) {
		
		//initially we have to check weather the userid is exist or not so we did 
		User user = userrepository.findById(userId)
				.orElseThrow(()-> new UserNotFoundException("User Not Found"));
		//just created instaces for teh required clasess
		List<Task> tasks = taskrepository.findByUserId(userId);
		List<TaskResponse> taskresponses = new ArrayList();
		
		/*here we are using List because list is bulk of objects 
		 * so we cannot add each object one by one 
		 * it shouble be clumsy,
		 *  so we used enhanced for loop 
		 */
		
		for(Task task : tasks) {
			//we created one instace for response taht we are returning here it will take each record seperately with number of tasks=number of instance
//			TaskResponse taskresponse = new TaskResponse();
//			taskresponse.setId(task.getId());
//			taskresponse.setTaskName(task.getTaskName());
//			taskresponse.setCreatedAt(task.getCreatedAt());
//			taskresponse.setStatus(task.getStatus());
			TaskResponse taskresponse = mapToTaskResponse(task);
			//here we are just adding to the taskresponses
			taskresponses.add(taskresponse);
			
		}
		logger.info("Task Retrival Successfull");
		//just returnning the object we need 
		return taskresponses;
	}
	
	
	public TaskResponse getTaskById(Long taskid) {
		
		
		getTaskForCurrentUser(taskid);
		//TaskResponse taskresponse = new TaskResponse();
		//we have to verify that task is exists or we need to throw an exception
		Task task = taskrepository.findById(taskid).orElseThrow(()->new TaskNotFoundException("Task Not Found"));
		
		//if exists we have to set the values in taskresponse object and return it
//		taskresponse.setId(task.getId());
//		taskresponse.setStatus(task.getStatus());
//		taskresponse.setCreatedAt(task.getCreatedAt());
//		taskresponse.setTaskName(task.getTaskName());
		logger.info("Task BY ID retrival successfull");
		return mapToTaskResponse(task);
	}

	public TaskResponse changeToComplete(Long taskId) {
		//TaskResponse taskresponse = new TaskResponse();
		//we have to verify the task id is exist or not 
		getTaskForCurrentUser(taskId);
		Task task = taskrepository.findById(taskId).orElseThrow(()->new TaskNotFoundException("Task Not Found"));
		
		//if exist we have to check weather the task status is in complete or not if complte we ahve to throw an exception whcihc is TaskAlreadyCompltedException
		if(task.getStatus() == TaskStatus.COMPLETED) {
			throw new TaskAlreadyCompletedException("Task Already Complted");
		}
		
		/*here we are just updating the status as Complted beacuse in above we cheked ,if it is complted we throws error 
		and if not that means it is in pending so here we are updating to Complted*/
		task.setStatus(TaskStatus.COMPLETED);
		
		//here we are using save method to update where i am storing that values ina new variable named as savedTask
		Task savedTask = taskrepository.save(task);
		
		//here we are appenidng the task deatils inso the Dto
//		taskresponse.setId(savedTask.getId());
//		taskresponse.setCreatedAt(savedTask.getCreatedAt());
//		taskresponse.setStatus(savedTask.getStatus());
//		taskresponse.setTaskName(savedTask.getTaskName());
		TaskResponse taskresponse = mapToTaskResponse(savedTask);
		logger.info("Task status changed to Complted " );
		return taskresponse;
		
	}
	
	public TaskOperationResponse deleteTaskById(Long taskid) {
		TaskOperationResponse taskresponse = new TaskOperationResponse();
		getTaskForCurrentUser(taskid);
		
		//verify task present or not if not thrown exception
		Task task = taskrepository.findById(taskid).orElseThrow(()->new TaskNotFoundException("Task Not Foumd"));
		//delete the task
		taskrepository.deleteById(taskid);
		//append the values for the TaskOperationResponse
		taskresponse.setSuccess(true);
		taskresponse.setMessage("Successfully deleted... "+task.getTaskName());
		taskresponse.setTask(null);
		logger.info("Task Deleted " );
		return taskresponse;
		
	}
	
	//update the taskname
	public TaskResponse updateTaskName(Long taskid,UpdateTaskRequest request) {
		
		getTaskForCurrentUser(taskid);
		//TaskResponse taskresponse = new TaskResponse();
		Task task = taskrepository.findById(taskid).orElseThrow(()->new TaskNotFoundException("Task Not Found"));
		
		if(task.getStatus() == TaskStatus.COMPLETED) {
			throw new TaskAlreadyCompletedException("Task already Completed..");
		}
		
		task.setTaskName(request.getTaskName());
		Task savedTask = taskrepository.save(task);
		
//		taskresponse.setCreatedAt(savedTask.getCreatedAt());
//		taskresponse.setId(savedTask.getId());
//		taskresponse.setStatus(savedTask.getStatus());
//		taskresponse.setTaskName(savedTask.getTaskName());
//		
		TaskResponse taskresponse = mapToTaskResponse(savedTask);
		logger.info("Task Name changed successfully " );
		return taskresponse;
	}
	
	private List<TaskResponse> getTaskByStatus(Long userId,TaskStatus status){
		
		List<TaskResponse> taskresponses = new ArrayList();
		User user = userrepository.findById(userId)
				.orElseThrow(()-> new UserNotFoundException("User Not Found"));
		
		List<Task> tasks = taskrepository.findByUserIdAndStatus(userId,status);
		for(Task task:tasks) {
//			TaskResponse response = new TaskResponse();
//			response.setId(task.getId());
//			response.setCreatedAt(task.getCreatedAt());
//			response.setTaskName(task.getTaskName());
//			response.setStatus(task.getStatus());
			TaskResponse response = mapToTaskResponse(task);
			
			taskresponses.add(response);
		}
		logger.info("Task By status trrival successfull " );
		return taskresponses;		
	}
	
	public List<TaskResponse> getCompltedTasks(Long userId){
		logger.info("Task status Complted  all tasks  " );
		return getTaskByStatus(userId,TaskStatus.COMPLETED);
	}
	
	public List<TaskResponse> getPendingTasks(Long userId){
		logger.info("Task status pending all tasks " );
		return getTaskByStatus(userId,TaskStatus.PENDING);
	}
	
	
//public List<TaskResponse> getPendingTasks(Long userId){
//		
//		List<TaskResponse> taskresponses = new ArrayList();
//		User user = userrepository.findById(userId)
//				.orElseThrow(()-> new UserNotFoundException("User Not Found"));
//		
//		List<Task> tasks = taskrepository.findByUserIdAndStatus(userId,TaskStatus.PENDING);
//		for(Task task:tasks) {
//			TaskResponse response = new TaskResponse();
//			response.setId(task.getId());
//			response.setCreatedAt(task.getCreatedAt());
//			response.setTaskName(task.getTaskName());
//			response.setStatus(task.getStatus());
//			
//			taskresponses.add(response);
//		}
//		
//		return taskresponses;
//			
//	}
	public Page<TaskResponse> getTasks(Long userId,int page,int size,String sort,String search){
		
		
		if(page < 0||size <=0 || size >100 ) {
			throw new InvalidSortParameterException("Invalid pagination parameters.\n"
					+ "Page must be >= 0 and size must be between 1 and 100.");
			
		}
		//first verify weather the user exist or not
		userrepository.findById(userId).orElseThrow(()->new UserNotFoundException("User Not Found..."));
		
		
		
		
		//take the sort arugumet in values and split into two one is field and another one is Direction 
		String[] values = sort.split(",");
		//we have throw an exception if the any of the given values are not there and filed is main importtant
		
		if(values.length != 2) {
			throw new InvalidSortParameterException("Invalid Inputs...");
		}
		String field = values[0].trim();
		String direction = values[1].trim();
		
		//take one variable with the datatype of the Sort where we are using the sort in the pagebale
		Sort springSort;
		
		//check weatehr the direct is desc or asec
		if(direction.equalsIgnoreCase("desc")) {
		    springSort = Sort.by(field).descending();
		} else {
			springSort = Sort.by(field).ascending();
		}
		
		//create a pagebale instance and call the request method
		
		Pageable pageable = PageRequest.of(page, size,springSort);
		
		if(search==null || search.isBlank()) {
			Page<Task> tasks = taskrepository.findByUserId(userId, pageable);
			
			return tasks.map(task -> {
				TaskResponse response = mapToTaskResponse(task);
			    return response;
			});
			//TaskResponse response = new TaskResponse();
			//	 response.setId(task.getId());
			//response.setTaskName(task.getTaskName());
			//response.setStatus(task.getStatus());
			//response.setCreatedAt(task.getCreatedAt());
		}else {
				
			Page<Task> tasks = taskrepository.findByUserIdAndTaskNameContaining(userId, search, pageable);
			
			return tasks.map(task -> {
				TaskResponse response = mapToTaskResponse(task);
			    return response;
			});
		}
		
		
		
		
		
		
	}
	//helper task for current user tasks 
	private Task getTaskForCurrentUser(Long taskid) {
		//find the Task
		Task task = taskrepository.findById(taskid).orElseThrow(()->new TaskNotFoundException("Task Not Found"));
		//now get the Current User from the CurrentUserService whiich is stored inside the SecurityContextHolder
		User user = currentUserService.getCurrentUser();
		//now compare the task id here the logic is task contains the User details so we are checking  user id and comparing the Current user id  
		if(task.getUser().getId()==user.getId()) {
			return task;
		} else {
			throw new  TaskNotFoundException("Task Not Found  In your Queue");
		}

	}
	
	
}

