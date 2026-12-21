package com.dsr.entity;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class EmployeeEntity {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long eid;
	private String ename;
	private String email;
	private String contact;
	private String password;
	private String address;
	private Long salary;
	private LocalDate joiningDate;
	
	@ManyToOne
	@JoinColumn(name ="Departmet_id")
	private DepartmentEntity department;
	
	@ManyToOne
	@JoinColumn(name ="Designation_id")
	private DesignationEntity designation;
	
	@ManyToOne
	@JoinColumn(name ="Role_id")
	private RoleEntity role;
	

	@ManyToOne
	@JoinColumn(name ="Manager_id")
	private EmployeeEntity manager;
	private Boolean status;
	
	public EmployeeEntity() {
		super();
		// TODO Auto-generated constructor stub
	}

	public EmployeeEntity(Long eid, String ename, String email, String contact, String password, String address,
			Long salary, LocalDate joiningDate, DepartmentEntity department, DesignationEntity designation,
			RoleEntity role, EmployeeEntity manager, Boolean status) {
		super();
		this.eid = eid;
		this.ename = ename;
		this.email = email;
		this.contact = contact;
		this.password = password;
		this.address = address;
		this.salary = salary;
		this.joiningDate = joiningDate;
		this.department = department;
		this.designation = designation;
		this.role = role;
		this.manager = manager;
		this.status = status;
	}

	public Long getEid() {
		return eid;
	}

	public void setEid(Long eid) {
		this.eid = eid;
	}

	public String getEname() {
		return ename;
	}

	public void setEname(String ename) {
		this.ename = ename;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getContact() {
		return contact;
	}

	public void setContact(String contact) {
		this.contact = contact;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public Long getSalary() {
		return salary;
	}

	public void setSalary(Long salary) {
		this.salary = salary;
	}

	public LocalDate getJoiningDate() {
		return joiningDate;
	}

	public void setJoiningDate(LocalDate joiningDate) {
		this.joiningDate = joiningDate;
	}

	public DepartmentEntity getDepartment() {
		return department;
	}

	public void setDepartment(DepartmentEntity department) {
		this.department = department;
	}

	public DesignationEntity getDesignation() {
		return designation;
	}

	public void setDesignation(DesignationEntity designation) {
		this.designation = designation;
	}

	public RoleEntity getRole() {
		return role;
	}

	public void setRole(RoleEntity role) {
		this.role = role;
	}

	public EmployeeEntity getManager() {
		return manager;
	}

	public void setManager(EmployeeEntity manager) {
		this.manager = manager;
	}

	public Boolean getStatus() {
		return status;
	}

	public void setStatus(Boolean status) {
		this.status = status;
	}
	
	
	                                                                                                                                          
	
	 
	}
