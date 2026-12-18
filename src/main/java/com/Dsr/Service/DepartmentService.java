package com.Dsr.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Dsr.Entity.DepartmentEntity;
import com.Dsr.Repository.DepartmentRepository;

@Service
public class DepartmentService {

	@Autowired
	private DepartmentRepository departmentRepository;
	
	 public DepartmentEntity addDepartment(DepartmentEntity department) {

	    
	        return departmentRepository.save(department);
	    }
	 
	 public List<DepartmentEntity> getAllDepartments() {

	        return departmentRepository.findAll();
	    }
	 
	 public DepartmentEntity getDepartmentById(Integer dId) {

	        return departmentRepository.findById(dId)
	                .orElseThrow(() ->
	                    new RuntimeException("Department not found"));
	    }

	 public DepartmentEntity updateDepartment(
	            DepartmentEntity department, Integer dId) {

	        DepartmentEntity existing =departmentRepository.findById(dId)
	        		.orElseThrow(() ->new RuntimeException("Department not found"));

	        existing.setDepartmentName(department.getDepartmentName());
	        existing.setDescription(department.getDescription());

	        return departmentRepository.save(existing);
	    }

	 
	    public String deleteDepartment(Integer dId) {

	        DepartmentEntity department = departmentRepository.findById(dId)
	                .orElseThrow(() -> new RuntimeException("Department not found"));

	        departmentRepository.delete(department);

	        return "Department deleted successfully";
	    }
}
