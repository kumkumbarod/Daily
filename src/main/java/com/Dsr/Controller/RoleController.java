package com.Dsr.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Dsr.Entity.RoleEntity;
import com.Dsr.Service.RoleService;

@RestController
@RequestMapping("/role")
public class RoleController {

	@Autowired
	private RoleService roleService;
	
	    @PostMapping
	   public ResponseEntity<RoleEntity> createRole(@RequestBody RoleEntity role) 
	    {
	    return ResponseEntity.ok(roleService.createRole(role));
	    }
	
	   @GetMapping
	    public ResponseEntity<List<RoleEntity>> getAllRoles()
	   {
	        return ResponseEntity.ok(roleService.getAllRoles());
	    }
	   
	   @GetMapping("/{id}")
	    public ResponseEntity<RoleEntity> getRoleById(@PathVariable Long id) {
	        return ResponseEntity.ok(roleService.getRoleById(id));
	    }
	   
	   @PutMapping("/{id}")
	    public ResponseEntity<RoleEntity> updateRole(@PathVariable Long id, @RequestBody RoleEntity role) {

	        return ResponseEntity.ok(roleService.updateRole(id, role));
	    }

	    @DeleteMapping("/{id}")
	    public ResponseEntity<String> deleteRole(@PathVariable Long id) {

	        roleService.deleteRole(id);

	        return ResponseEntity.ok("Role deleted successfully");
	    }

}
