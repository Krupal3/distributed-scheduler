package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.BatchJobAudit;

@Repository
public interface BatchJobAuditRepo  extends JpaRepository<BatchJobAudit, Long>{

}
