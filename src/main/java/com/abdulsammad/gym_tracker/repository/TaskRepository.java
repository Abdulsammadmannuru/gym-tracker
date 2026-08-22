package com.abdulsammad.gym_tracker.repository;



import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;
import com.abdulsammad.gym_tracker.entity.Task;
import com.abdulsammad.gym_tracker.entity.TaskStatus;
import java.util.List;

public interface TaskRepository extends JpaRepository<Task,Long> {

	List<Task> findByUserId(Long userId);
	List<Task> findByUserIdAndStatus(Long userId,TaskStatus status);
	Page<Task> findByUserId(Long userId,Pageable pageable);
	Page<Task> findByUserIdAndTaskNameContaining(Long userId,String search,Pageable pageable);
	
}
	
	
