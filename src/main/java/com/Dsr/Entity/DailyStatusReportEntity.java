package com.dsr.entity;

import java.time.LocalDate;

import jakarta.persistence.*;

@Entity
public class DailyStatusReportEntity {

	   @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long reportId;

	    private LocalDate reportDate;
	    private String workCompleted;
	    private String workPending;
	    private String nextDayPlan;
	    private double workingHours;

	    @ManyToOne
	    @JoinColumn(name = "employee_id")
	    private EmployeeEntity employee;
	    

		   public DailyStatusReportEntity() {
			super();
			// TODO Auto-generated constructor stub
		}


		   public DailyStatusReportEntity(Long reportId, LocalDate reportDate, String workCompleted, String workPending,
				String nextDayPlan, double workingHours, EmployeeEntity employee) {
			super();
			this.reportId = reportId;
			this.reportDate = reportDate;
			this.workCompleted = workCompleted;
			this.workPending = workPending;
			this.nextDayPlan = nextDayPlan;
			this.workingHours = workingHours;
			this.employee = employee;
		   }


		   public Long getReportId() {
			   return reportId;
		   }


		   public void setReportId(Long reportId) {
			   this.reportId = reportId;
		   }


		   public LocalDate getReportDate() {
			   return reportDate;
		   }


		   public void setReportDate(LocalDate reportDate) {
			   this.reportDate = reportDate;
		   }


		   public String getWorkCompleted() {
			   return workCompleted;
		   }


		   public void setWorkCompleted(String workCompleted) {
			   this.workCompleted = workCompleted;
		   }


		   public String getWorkPending() {
			   return workPending;
		   }


		   public void setWorkPending(String workPending) {
			   this.workPending = workPending;
		   }


		   public String getNextDayPlan() {
			   return nextDayPlan;
		   }


		   public void setNextDayPlan(String nextDayPlan) {
			   this.nextDayPlan = nextDayPlan;
		   }


		   public double getWorkingHours() {
			   return workingHours;
		   }


		   public void setWorkingHours(double workingHours) {
			   this.workingHours = workingHours;
		   }


		   public EmployeeEntity getEmployee() {
			   return employee;
		   }


		   public void setEmployee(EmployeeEntity employee) {
			   this.employee = employee;
		   }

		   
}
