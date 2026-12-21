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

import com.dsr.Service.BlockerService;
import com.dsr.entity.BlockerEntity;
import com.dsr.entity.TaskEntity;

@RestController
@RequestMapping("/blocker")
public class BlockerController {

	  @Autowired
	    private BlockerService blockerService;

	    @PostMapping
	    public BlockerEntity create(@RequestBody BlockerEntity blocker) 
	    {

	        return blockerService.create(blocker);
	    }

	@GetMapping
	public List<BlockerEntity> getAll()
	{
		return blockerService.getAll();
	}
	
	 @GetMapping("/{blockerId}")
	 public BlockerEntity getById(@PathVariable Long blockerId)
	 {
		 return blockerService.getById(blockerId);
	 }
	 
	 @PutMapping("/{blockerId}")
	 public BlockerEntity update(@PathVariable Long blockerId,@RequestBody BlockerEntity blocker)
	 {
		 return blockerService.update(blockerId,blocker);
	 }

	 @DeleteMapping("/{blockerId}")
	 public void delete(@PathVariable Long blockerId)
	 {
		blockerService.delete(blockerId);
	 }
}
