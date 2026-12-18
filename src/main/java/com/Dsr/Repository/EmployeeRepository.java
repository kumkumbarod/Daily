package com.Dsr.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Dsr.Entity.EmployeeEntity;

public interface EmployeeRepository extends JpaRepository <EmployeeEntity , Integer> {


}
