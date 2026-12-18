package com.Dsr.Controller;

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

import com.Dsr.Entity.DepartmentEntity;
import com.Dsr.Service.DepartmentService;

@RestController
@RequestMapping("/department")
public class DepartmentController {

	@Autowired
	private DepartmentService departmentService;
	
    @PostMapping
    public DepartmentEntity addDepartment(@RequestBody DepartmentEntity department) {

        return departmentService.addDepartment(department);
    }

   
    @GetMapping
    public List<DepartmentEntity> getAllDepartments() {

        return departmentService.getAllDepartments();
    }

  
    @GetMapping("/{dId}")
    public DepartmentEntity getDepartmentById(@PathVariable Integer dId) {

        return departmentService.getDepartmentById(dId);
    }


    @PutMapping("/{dId}")
    public DepartmentEntity updateDepartment(@RequestBody DepartmentEntity department,@PathVariable Integer dId) {

        return departmentService.updateDepartment(department, dId);
    }

   
    @DeleteMapping("/{dId}")
    public String deleteDepartment(@PathVariable Integer dId) {

        return departmentService.deleteDepartment(dId);
    }
}
