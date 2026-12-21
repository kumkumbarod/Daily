package com.dsr.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dsr.Repository.DailyStatusReportRepository;
import com.dsr.Repository.EmployeeRepository;
import com.dsr.entity.DailyStatusReportEntity;
import com.dsr.entity.EmployeeEntity;
import com.dsr.entity.TaskEntity;

@Service
public class DailyStatusReportService {

	@Autowired
	private DailyStatusReportRepository dsrRepository;
	
	 @Autowired
	private EmployeeRepository employeeRepository;
	 
	 public DailyStatusReportEntity create(DailyStatusReportEntity dsr)
	 {
		 Long eid = dsr.getEmployee().getEid();
			EmployeeEntity emp = employeeRepository.findById(eid)
			        .orElseThrow(() -> new RuntimeException("Employee not found"));

			dsr.setEmployee(emp);
		return dsrRepository.save(dsr);	 
	 }

	 public List<DailyStatusReportEntity> getAll() {
	
		return dsrRepository.findAll();
	 }

		public DailyStatusReportEntity getById(Long reportId) {
		
			return dsrRepository.findById(reportId)
					.orElseThrow(()->new RuntimeException("daily status not found...."));
		}

		public void delete(Long reportId)
		{
			
			dsrRepository.deleteById(reportId);
		}

		public DailyStatusReportEntity update(Long reportId, DailyStatusReportEntity report) {
		
			DailyStatusReportEntity exist =dsrRepository.findById(reportId).
					orElseThrow(()-> new RuntimeException("Report not found..."));
			exist.setReportDate(report.getReportDate());
			exist.setWorkCompleted(report.getWorkCompleted());
			exist.setWorkPending(report.getWorkPending());
			exist.setNextDayPlan(report.getNextDayPlan());
			exist.setWorkingHours(report.getWorkingHours());

		    if (report.getEmployee() != null) {

		        Long eid = report.getEmployee().getEid();

		        EmployeeEntity employee = employeeRepository.findById(eid)
		                .orElseThrow(() ->new RuntimeException("Employee not found"));

		              exist.setEmployee(employee);
		    }
			
			
			return dsrRepository.save(exist);

		}
}
