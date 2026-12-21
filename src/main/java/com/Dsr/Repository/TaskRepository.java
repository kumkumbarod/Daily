package com.dsr.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.dsr.entity.TaskEntity;

public interface TaskRepository extends JpaRepository<TaskEntity ,Long> {

}
