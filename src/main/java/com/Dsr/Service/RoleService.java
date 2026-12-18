package com.Dsr.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Dsr.Entity.RoleEntity;
import com.Dsr.Repository.RoleRepository;

@Service
public class RoleService {

	@Autowired
	private RoleRepository roleRepository;
	
	  public RoleEntity createRole(RoleEntity role) {
	  
	        return roleRepository.save(role);
	    }

	
	public List<RoleEntity> getAllRoles()
	{
		return roleRepository.findAll();	
	}
	
	public RoleEntity getRoleById(Long id)
	{
	        return roleRepository.findById(id)
	                .orElseThrow(() ->
	                        new RuntimeException("Role not found with id: " + id));
	 }

	     public RoleEntity updateRole(Long id, RoleEntity role) {

	        RoleEntity existingRole = getRoleById(id);

	        existingRole.setRoleName(role.getRoleName());
	        existingRole.setDescription(role.getDescription());
	        existingRole.setActive(role.getActive());

	        return roleRepository.save(existingRole);
	    }

	    
	    public void deleteRole(Long id) {
	        RoleEntity existingRole = getRoleById(id);
	        roleRepository.delete(existingRole);
	    }
	
	
	
}

