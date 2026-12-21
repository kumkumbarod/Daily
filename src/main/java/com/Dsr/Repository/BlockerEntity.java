package com.dsr.entity;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class BlockerEntity {

	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long blockerId;
	    private String blockerTitle;
	    private String blockerDescription;
	    private String blockerStatus;
	    private LocalDate createdDate;
	    private LocalDate resolvedDate;

	    @ManyToOne
	    @JoinColumn(name = "employee_id")
	    private EmployeeEntity employee;

		public BlockerEntity() {
			super();
			// TODO Auto-generated constructor stub
		}

		public BlockerEntity(Long blockerId, String blockerTitle, String blockerDescription, String blockerStatus,
				LocalDate createdDate, LocalDate resolvedDate, EmployeeEntity employee) {
			super();
			this.blockerId = blockerId;
			this.blockerTitle = blockerTitle;
			this.blockerDescription = blockerDescription;
			this.blockerStatus = blockerStatus;
			this.createdDate = createdDate;
			this.resolvedDate = resolvedDate;
			this.employee = employee;
		}

		public Long getBlockerId() {
			return blockerId;
		}

		public void setBlockerId(Long blockerId) {
			this.blockerId = blockerId;
		}

		public String getBlockerTitle() {
			return blockerTitle;
		}

		public void setBlockerTitle(String blockerTitle) {
			this.blockerTitle = blockerTitle;
		}

		public String getBlockerDescription() {
			return blockerDescription;
		}

		public void setBlockerDescription(String blockerDescription) {
			this.blockerDescription = blockerDescription;
		}

		public String getBlockerStatus() {
			return blockerStatus;
		}

		public void setBlockerStatus(String blockerStatus) {
			this.blockerStatus = blockerStatus;
		}

		public LocalDate getCreatedDate() {
			return createdDate;
		}

		public void setCreatedDate(LocalDate createdDate) {
			this.createdDate = createdDate;
		}

		public LocalDate getResolvedDate() {
			return resolvedDate;
		}

		public void setResolvedDate(LocalDate resolvedDate) {
			this.resolvedDate = resolvedDate;
		}

		public EmployeeEntity getEmployee() {
			return employee;
		}

		public void setEmployee(EmployeeEntity employee) {
			this.employee = employee;
		}
	    
	    
}
