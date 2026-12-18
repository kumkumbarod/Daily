package com.Dsr.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.Dsr.Entity.EmployeeEntity;
import com.Dsr.Service.EmployeeService;

@RestController
@RequestMapping("/employee")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;


   
    @PostMapping
    public EmployeeEntity createEmployee(
            @RequestBody EmployeeEntity emp) {

        return employeeService.addEmployee(emp);
    }



    @GetMapping
    public List<EmployeeEntity> getEmployee() {
        return employeeService.getEmployee();
    }


    
    @GetMapping("/{eid}")
    public EmployeeEntity getEmployeeById(
            @PathVariable Integer eid) {

        return employeeService.getEmployeeById(eid);
    }


   
    @DeleteMapping("/{eid}")
    public String deleteEmployee(
            @PathVariable Integer eid) {

        employeeService.deleteEmployee(eid);
        return "Employee deleted successfully";
    }
    
    @PutMapping("/{eid}")
    public EmployeeEntity updateEmployee(@PathVariable Integer eid,@RequestBody EmployeeEntity emp) {

        return employeeService.updateEmployee(eid, emp);
    }
}