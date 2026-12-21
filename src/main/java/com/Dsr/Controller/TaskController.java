package com.dsr.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dsr.Service.TaskService;
import com.dsr.entity.TaskEntity;

@RestController
@RequestMapping("/task")
public class TaskController {

	@Autowired
	private TaskService taskService;
	
	@PostMapping
	public TaskEntity create(@RequestBody TaskEntity task)
	{
		return taskService.create(task);
	}
	
	 @GetMapping
	 public List<TaskEntity> getAll()
	 {
		 return taskService.getAll();
	 }
	
	 @GetMapping("/{taskid}")
	 public TaskEntity getById(@PathVariable Long taskid)
	 {
		 return taskService.getById(taskid);
	 }
	 
	 @PutMapping("/{taskid}")
	 public TaskEntity update(@PathVariable Long taskid,@RequestBody TaskEntity task)
	 {
		 return taskService.update(taskid,task);
	 }
	 
	 @DeleteMapping("/{taskid}")
	 public void delete(@PathVariable Long taskid)
	 {
		taskService.delete(taskid);
	 }
}

