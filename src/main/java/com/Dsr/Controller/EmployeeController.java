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

import com.dsr.Service.EmployeeService;
import com.dsr.entity.EmployeeEntity;

@RestController
@RequestMapping("/employee")
public class EmployeeController {

	@Autowired
	private EmployeeService employeeService;
	
	@PostMapping
	public EmployeeEntity create(@RequestBody EmployeeEntity employee)
	{
		return employeeService.create(employee);
	}
	
	@GetMapping
	public List<EmployeeEntity> getAll()
	{
		return employeeService.getAll();
	}
	
	 @GetMapping("/{eid}")
	 public EmployeeEntity getEmployeeById(@PathVariable Long eid)
	 {

	        return employeeService.getEmployeeById(eid);
	 }
	  
	 @PutMapping("/{eid}")
	    public EmployeeEntity updateEmployee(@PathVariable Long eid,@RequestBody EmployeeEntity emp) {

	        return employeeService.updateEmployee(eid, emp);
	    }
	 @DeleteMapping("/{eid}")
	 public void delete(EmployeeEntity emp)
	 {
		 employeeService.delete(emp);
	 }
	 
}
