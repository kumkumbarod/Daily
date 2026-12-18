package com.Dsr.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Dsr.Entity.ManagerEntity;

public interface ManagerRepository extends JpaRepository<ManagerEntity,Long> {

}
