package com.Dsr.Entity;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class RoleEntity {

	   @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;
	    private String roleName;
	    private String description;
	    private Boolean active = true;
	    
	    @OneToMany(mappedBy = "role")
	    @JsonIgnore
	    private List<EmployeeEntity> employees;
	    
	    
		public RoleEntity(Long id, String roleName, String description, Boolean active,
				List<EmployeeEntity> employees) {
			super();
			this.id = id;
			this.roleName = roleName;
			this.description = description;
			this.active = active;
			this.employees = employees;
		}
		
		public RoleEntity() {
			super();
			// TODO Auto-generated constructor stub
		}

		public Long getId() {
			return id;
		}
		public void setId(Long id) {
			this.id = id;
		}
		public String getRoleName() {
			return roleName;
		}
		public void setRoleName(String roleName) {
			this.roleName = roleName;
		}
		public String getDescription() {
			return description;
		}
		public void setDescription(String description) {
			this.description = description;
		}
		public Boolean getActive() {
			return active;
		}
		public void setActive(Boolean active) {
			this.active = active;
		}
		public List<EmployeeEntity> getEmployees() {
			return employees;
		}
		public void setEmployees(List<EmployeeEntity> employees) {
			this.employees = employees;
		}
	    

	
}
