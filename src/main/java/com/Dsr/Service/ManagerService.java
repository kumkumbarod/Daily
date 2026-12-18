package com.Dsr.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Dsr.Entity.ManagerEntity;
import com.Dsr.Repository.ManagerRepository;

@Service
public class ManagerService {

	@Autowired
    private ManagerRepository managerRepository;

   
    public ManagerEntity addManager(ManagerEntity manager) {
        return managerRepository.save(manager);
    }

  
    public List<ManagerEntity> getAllManagers() {
        return managerRepository.findAll();
    }

   
    public ManagerEntity getManagerById(Long managerId) {
        return managerRepository.findById(managerId)
                .orElse(null);
    }

   
    public void deleteManager(Long managerId) {
        managerRepository.deleteById(managerId);
    }
}
