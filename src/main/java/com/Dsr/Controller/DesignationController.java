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

import com.Dsr.Entity.DesignationEntity;
import com.Dsr.Service.DesignationService;

@RestController
@RequestMapping("/designation")
public class DesignationController {
	@Autowired
	private DesignationService designationService;
	
	  @PostMapping
	    public DesignationEntity addDesignation(@RequestBody DesignationEntity designation) {

	        return designationService.addDesignation(designation);
	    }

	  
	    @GetMapping
	    public List<DesignationEntity> getAllDesignations() {

	        return designationService.getAllDesignations();
	    }

	
	    @GetMapping("/{designationId}")
	    public DesignationEntity getDesignationById(@PathVariable Long designationId ) {

	        return designationService.getDesignationById(designationId);
	    }


	    @PutMapping("/{designationId}")
	    public DesignationEntity updateDesignation(@RequestBody DesignationEntity designation,@PathVariable Long designationId) {

	        return designationService.updateDesignation(designation, designationId);
	    }

	    
	    @DeleteMapping("/{designationId}")
	    public String deleteDesignation(@PathVariable Long designationId) {

	        return designationService.deleteDesignation(designationId);
	    }
	
}
