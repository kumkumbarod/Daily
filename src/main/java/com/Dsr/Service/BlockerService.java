package com.dsr.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dsr.Repository.BlockerRepository;
import com.dsr.Repository.EmployeeRepository;
import com.dsr.entity.BlockerEntity;
import com.dsr.entity.EmployeeEntity;
import com.dsr.entity.TaskEntity;

@Service
public class BlockerService {


    @Autowired
    private BlockerRepository blockerRepository;
    
    @Autowired
    private EmployeeRepository employeeRepository;
    
    public BlockerEntity create(BlockerEntity blocker)
    {
    	Long eid = blocker.getEmployee().getEid();
		EmployeeEntity emp = employeeRepository.findById(eid)
		        .orElseThrow(() -> new RuntimeException("Employee not found"));
		
	    blocker.setEmployee(emp);
	    
    	return blockerRepository.save(blocker);
    	
    }

	public List<BlockerEntity> getAll() {
		
		return blockerRepository.findAll();
	}
    
	public BlockerEntity getById(Long blockerId)
	{
		return blockerRepository.findById(blockerId)
				.orElseThrow(()->new RuntimeException("blocker not found...."));
	}

	public void delete(Long taskid)
	{
		
		 blockerRepository.deleteById(taskid);
	}

	public BlockerEntity update(Long blockerId, BlockerEntity blocker) {
		
		BlockerEntity exist= blockerRepository.findById(blockerId).
				orElseThrow(()-> new RuntimeException("block not found..."));
		
		exist.setBlockerTitle(blocker.getBlockerTitle());
		exist.setBlockerDescription(blocker.getBlockerDescription());
		exist.setBlockerStatus(blocker.getBlockerStatus());
		exist.setCreatedDate(blocker.getCreatedDate());
		exist.setResolvedDate(blocker.getResolvedDate());

	    if (blocker.getEmployee() != null) {

	        Long eid = blocker.getEmployee().getEid();

	        EmployeeEntity employee = employeeRepository.findById(eid)
	                .orElseThrow(() ->new RuntimeException("Employee not found"));

	        exist.setEmployee(employee);
	    }
		
		return blockerRepository.save(exist);
	}

}
