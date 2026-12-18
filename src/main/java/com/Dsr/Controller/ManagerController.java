package com.Dsr.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Dsr.Entity.ManagerEntity;
import com.Dsr.Service.ManagerService;

@RestController
@RequestMapping("/manager")
public class ManagerController {

	  @Autowired
	    private ManagerService managerService;

	   
	    @PostMapping("/add")
	    public ManagerEntity addManager(@RequestBody ManagerEntity manager) {

	        return managerService.addManager(manager);
	    }

	 
	    @GetMapping("/all")
	    public List<ManagerEntity> getAllManagers() {
	        return managerService.getAllManagers();
	    }

	  
	    @GetMapping("/{managerId}")
	    public ManagerEntity getManagerById(@PathVariable Long managerId) {

	        return managerService.getManagerById(managerId);
	    }

	 
	    @DeleteMapping("/{managerId}")
	    public String deleteManager(
	            @PathVariable Long managerId) {

	        managerService.deleteManager(managerId);
	        return "Manager deleted successfully";
	    }
}
