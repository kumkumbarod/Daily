package com.dsr.Controller;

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

import com.dsr.Service.DailyStatusReportService;
import com.dsr.entity.DailyStatusReportEntity;

@RestController
@RequestMapping("/dsr")
public class DailyStatusController {

	@Autowired
	private DailyStatusReportService dsrService;
	
	@PostMapping
	public DailyStatusReportEntity create(@RequestBody DailyStatusReportEntity dsr)
	{
		return dsrService.create(dsr);
	}
	
	@GetMapping
	public List<DailyStatusReportEntity> getAll()
	{
		return dsrService.getAll();
	}
	
	@GetMapping("/{reportId}")
	public DailyStatusReportEntity getById(@PathVariable Long reportId)
	{
		return dsrService.getById(reportId);
	}
	
	@DeleteMapping("/{reportId}")
	public void delete(@PathVariable Long reportId)
	{
		dsrService.delete(reportId);
	}
	
	
	  @PutMapping("/{reportId}")
	    public DailyStatusReportEntity update(@PathVariable Long reportId,@RequestBody DailyStatusReportEntity report) {

	        return dsrService.update(reportId, report);
	    }
	
	
	
}
