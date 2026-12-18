package com.Dsr.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Dsr.Entity.DesignationEntity;
import com.Dsr.Repository.DesignationRepository;

@Service
public class DesignationService {
	 
	@Autowired
	private DesignationRepository designationRepository;
	
	 public DesignationEntity addDesignation(DesignationEntity designation)
	 {
	        return designationRepository.save(designation);
	 }
	 
	 public List<DesignationEntity> getAllDesignations() 
	 {

	        return designationRepository.findAll();
	    }
	 
	 public DesignationEntity getDesignationById(Long designationId) {

		    return designationRepository.findById(designationId)
		            .orElseThrow(() ->new RuntimeException("Designation not found"));
		}
	 
	  public DesignationEntity updateDesignation(DesignationEntity designation, Long designationId) {

	        DesignationEntity existing =designationRepository.findById(designationId)
	                .orElseThrow(() ->new RuntimeException("Designation not found"));

	        existing.setDesignationName(designation.getDesignationName());
	        existing.setDescription(designation.getDescription());

	        return designationRepository.save(existing);
	    }

	   
	    public String deleteDesignation(Long designationId) {

	        DesignationEntity designation =designationRepository.findById(designationId)
	                .orElseThrow(() -> new RuntimeException("Designation not found"));

	        designationRepository.delete(designation);

	        return "Designation deleted successfully";
	    }
	 
}
