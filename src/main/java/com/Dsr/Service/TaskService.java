package com.dsr.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dsr.Repository.EmployeeRepository;
import com.dsr.Repository.TaskRepository;
import com.dsr.entity.EmployeeEntity;
import com.dsr.entity.TaskEntity;

@Service
public class TaskService {

	@Autowired
	private TaskRepository taskRepository;
	
	@Autowired
	private EmployeeRepository employeeRepository;
	
	public TaskEntity create(TaskEntity task)
	{
		Long eid = task.getEmployee().getEid();
		EmployeeEntity emp = employeeRepository.findById(eid)
		        .orElseThrow(() -> new RuntimeException("Employee not found"));

		task.setEmployee(emp);
		
		return taskRepository.save(task);
	}
	
	public List<TaskEntity> getAll()
	{
		return taskRepository.findAll();
	}
	
	public TaskEntity getById(Long taskid)
	{
		return taskRepository.findById(taskid)
				.orElseThrow(()->new RuntimeException("Task not found...."));
	}

	public void delete(Long taskid)
	{
		
		 taskRepository.deleteById(taskid);
	}

	public TaskEntity update(Long taskid,TaskEntity task) {
		
		TaskEntity exist =taskRepository.findById(taskid).
				orElseThrow(()-> new RuntimeException("Task not found..."));
		exist.setTaskTitle(task.getTaskTitle());
		exist.setTaskDescription(task.getTaskDescription());
		exist.setTaskStatus(task.getTaskStatus());
		exist.setAssignedDate(task.getAssignedDate());
		exist.setDueDate(task.getDueDate());
		exist.setEmployee(task.getEmployee());
		
		return taskRepository.save(task);
	}
}

