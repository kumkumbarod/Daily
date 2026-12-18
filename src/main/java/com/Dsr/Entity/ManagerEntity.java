package com.Dsr.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;



@Entity
public class ManagerEntity {

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long managerId;

	    @ManyToOne
	    @JoinColumn(name = "employee_id")
	    private EmployeeEntity employee;

	    
		public ManagerEntity(Long managerId, EmployeeEntity employee) {
			super();
			this.managerId = managerId;
			this.employee = employee;
		}
		
		public ManagerEntity() {
			super();
			// TODO Auto-generated constructor stub
		}
    
		

		public Long getManagerId() {
			return managerId;
		}

		public void setManagerId(Long managerId) {
			this.managerId = managerId;
		}

		public EmployeeEntity getEmployee() {
			return employee;
		}

		public void setEmployee(EmployeeEntity employee) {
			this.employee = employee;
		}
    

}
