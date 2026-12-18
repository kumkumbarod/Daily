package com.Dsr.Entity;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class DesignationEntity {

	 	@Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long designationId;

	    private String designationName;

	    private String description;
	    

	    @OneToMany(mappedBy = "designation")
	    @JsonIgnore
	    private List<EmployeeEntity> employees;


		public Long getDesignationId() {
			return designationId;
		}


		public void setDesignationId(Long designationId) {
			this.designationId = designationId;
		}


		public String getDesignationName() {
			return designationName;
		}


		public void setDesignationName(String designationName) {
			this.designationName = designationName;
		}


		public String getDescription() {
			return description;
		}


		public void setDescription(String description) {
			this.description = description;
		}


		public List<EmployeeEntity> getEmployees() {
			return employees;
		}


		public void setEmployees(List<EmployeeEntity> employees) {
			this.employees = employees;
		}


		public DesignationEntity(Long designationId, String designationName, String description,
				List<EmployeeEntity> employees) {
			super();
			this.designationId = designationId;
			this.designationName = designationName;
			this.description = description;
			this.employees = employees;
		}


		public DesignationEntity() {
			super();
			// TODO Auto-generated constructor stub
		}

		
	    
}
