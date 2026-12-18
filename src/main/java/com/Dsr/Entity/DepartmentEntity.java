package com.Dsr.Entity;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class DepartmentEntity {

	@Id
	@GeneratedValue(strategy=GenerationType.AUTO)
	private Integer dId;
	
	private String departmentName;
	private String description;
	

	@OneToMany(mappedBy = "department")
    @JsonIgnore
    private List<EmployeeEntity> employees;
	
	public DepartmentEntity(Integer dId, String departmentName, String description, List<EmployeeEntity> employees) {
		super();
		this.dId = dId;
		this.departmentName = departmentName;
		this.description = description;
		this.employees = employees;
	}

	
	public DepartmentEntity() {
		super();
		// TODO Auto-generated constructor stub
	}


	public Integer getdId() {
		return dId;
	}

	public void setdId(Integer dId) {
		this.dId = dId;
	}

	public String getDepartmentName() {
		return departmentName;
	}

	public void setDepartmentName(String departmentName) {
		this.departmentName = departmentName;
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

	
	
}
