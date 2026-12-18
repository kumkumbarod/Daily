package com.Dsr.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import com.Dsr.Entity.DepartmentEntity;
import com.Dsr.Entity.DesignationEntity;
import com.Dsr.Entity.EmployeeEntity;
import com.Dsr.Entity.ManagerEntity;
import com.Dsr.Entity.RoleEntity;
import com.Dsr.Repository.DepartmentRepository;
import com.Dsr.Repository.DesignationRepository;
import com.Dsr.Repository.EmployeeRepository;
import com.Dsr.Repository.ManagerRepository;
import com.Dsr.Repository.RoleRepository;

@Service 
public class EmployeeService {

	   @Autowired
	    private EmployeeRepository employeeRepository;

	    @Autowired
	    private DepartmentRepository departmentRepository;

	    @Autowired
	    private DesignationRepository designationRepository;

	    @Autowired
	    private ManagerRepository managerRepository;

	    @Autowired
	    private RoleRepository roleRepository;


	    // Add Employee
	    public EmployeeEntity addEmployee(EmployeeEntity emp) {

	        emp.setDepartment(
	            departmentRepository.findById( emp.getDepartment()
	            		.getdId()).orElseThrow(() -> new RuntimeException("Department not found")));

	        emp.setDesignation(designationRepository.findById(emp.getDesignation()
	        		.getDesignationId() ).orElseThrow(() -> new RuntimeException("Designation not found")));
	       
	       
	        if (emp.getManager() != null) {

	            Integer managerId = emp.getManager().getEid();

	            EmployeeEntity manager = employeeRepository
	                    .findById(managerId)
	                    .orElseThrow(() ->
	                        new RuntimeException("Manager not found"));

	            emp.setManager(manager);
	        }

	     
	        emp.setRole(
	            roleRepository.findById(
	                emp.getRole().getId()
	            ).orElseThrow(() -> new RuntimeException("Role not found"))
	        );

	        return employeeRepository.save(emp);
	    }

	    public List<EmployeeEntity> getEmployee() {
	        return employeeRepository.findAll();
	    }

	    public EmployeeEntity getEmployeeById(Integer eid) {
	        return employeeRepository.findById(eid)
	                .orElse(null);
	    }

	    public void deleteEmployee(Integer eid) {
	        employeeRepository.deleteById(eid);
	    }
	    
	    public EmployeeEntity updateEmployee(Integer eid, EmployeeEntity emp) {

	 
	        EmployeeEntity existingEmp = employeeRepository.findById(eid)
	                .orElseThrow(() -> new RuntimeException("Employee not found"));

	     
	        existingEmp.setEname(emp.getEname());
	        existingEmp.setEmail(emp.getEmail());
	        existingEmp.setContact(emp.getContact());
	        existingEmp.setAddress(emp.getAddress());
	        existingEmp.setJoiningdate(emp.getJoiningdate());
	        existingEmp.setSalary(emp.getSalary());
	        existingEmp.setStatus(emp.isStatus());

	       
	        DepartmentEntity department = departmentRepository.findById(
	                emp.getDepartment().getdId())
	                .orElseThrow(() -> new RuntimeException("Department not found"));

	        existingEmp.setDepartment(department);

	    
	        DesignationEntity designation = designationRepository.findById(
	                emp.getDesignation().getDesignationId())
	                .orElseThrow(() -> new RuntimeException("Designation not found"));

	        existingEmp.setDesignation(designation);

	        EmployeeEntity manager = employeeRepository.findById(emp.getManager().getEid())
	        		.orElseThrow(() -> new RuntimeException("Manager not found"));

	        	existingEmp.setManager(manager);

	    
	        RoleEntity role = roleRepository.findById(
	                emp.getRole().getId())
	                .orElseThrow(() -> new RuntimeException("Role not found"));

	        existingEmp.setRole(role);

	        return employeeRepository.save(existingEmp);
	    }
}
