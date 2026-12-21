package com.dsr.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dsr.Repository.DepartmentRepository;
import com.dsr.Repository.DesignationRepository;
import com.dsr.Repository.EmployeeRepository;
import com.dsr.Repository.RoleRepository;
import com.dsr.entity.DepartmentEntity;
import com.dsr.entity.DesignationEntity;
import com.dsr.entity.EmployeeEntity;
import com.dsr.entity.RoleEntity;

@Service
public class EmployeeService {

	@Autowired
	private EmployeeRepository employeeRepository;
	
	 @Autowired
	 private DepartmentRepository departmentRepository;
	 
	 @Autowired
	 private DesignationRepository designationRepository;
	 
	 @Autowired
	 private RoleRepository roleRepository;
	 
	 
	public EmployeeEntity create(EmployeeEntity employee)
	{
		if(employee.getDepartment() != null)
		{
			   Long departmentId =employee.getDepartment().getDId();

				    employee.setDepartment(departmentRepository.findById(departmentId)
				            .orElseThrow(() -> new RuntimeException("Department not found")));
		}
		
	   if (employee.getDesignation() != null) 
	   {
	            Long designationId = employee.getDesignation().getDesignationId();

	            employee.setDesignation(designationRepository.findById(designationId)
	                    .orElseThrow(() -> new RuntimeException("Designation not found...")));
	    }
		   
	   if (employee.getRole() != null) {
           Long roleId = employee.getRole().getId();

           employee.setRole(roleRepository.findById(roleId)
                   .orElseThrow(() -> new RuntimeException("Role not found...")));
       }
	   
	   if (employee.getManager() != null) {
           Long managerId = employee.getManager().getEid();

           employee.setManager(employeeRepository.findById(managerId)
                   .orElseThrow(() ->new RuntimeException("Manager not found...")));
       }
	   
		return employeeRepository.save(employee);
		
	}
	
	public List<EmployeeEntity> getAll()
	{
		return employeeRepository.findAll();
		
	}

	public EmployeeEntity getEmployeeById(Long eid) {
		
		return employeeRepository.findById(eid)
				.orElseThrow(()-> new RuntimeException("Employee is not found..."));
	}
	
	
	public void delete(EmployeeEntity employee)
	{
		employeeRepository.delete(employee);
		
	}

	public EmployeeEntity updateEmployee(Long eid, EmployeeEntity emp) 
	{
		EmployeeEntity existingEmp = employeeRepository.findById(eid)
            .orElseThrow(() -> new RuntimeException("Employee not found"));

    
    existingEmp.setEname(emp.getEname());
    existingEmp.setEmail(emp.getEmail());
    existingEmp.setContact(emp.getContact());
    existingEmp.setAddress(emp.getAddress());
    existingEmp.setJoiningDate(emp.getJoiningDate());
    existingEmp.setSalary(emp.getSalary());
    existingEmp.setStatus(emp.getStatus());

   
    DepartmentEntity department = departmentRepository.findById(emp.getDepartment().getDId())
            .orElseThrow(() -> new RuntimeException("Department not found"));

    existingEmp.setDepartment(department);


    DesignationEntity designation = designationRepository.findById(emp.getDesignation().getDesignationId())
            .orElseThrow(() -> new RuntimeException("Designation not found"));

    existingEmp.setDesignation(designation);

    EmployeeEntity manager = employeeRepository.findById(emp.getManager().getEid())
    		.orElseThrow(() -> new RuntimeException("Manager not found"));

    	existingEmp.setManager(manager);


    RoleEntity role = roleRepository.findById(emp.getRole().getId())
            .orElseThrow(() -> new RuntimeException("Role not found"));

    existingEmp.setRole(role);

    return employeeRepository.save(existingEmp);
}
	
}
