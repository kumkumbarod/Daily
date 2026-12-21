package com.dsr.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.dsr.entity.DailyStatusReportEntity;

public interface DailyStatusReportRepository extends JpaRepository<DailyStatusReportEntity , Long> {

}
