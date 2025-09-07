package com.example.demo.service;

import java.net.InetAddress;
import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import com.example.demo.entity.BatchJobAudit;
import com.example.demo.repository.BatchJobAuditRepo;

import lombok.extern.slf4j.Slf4j;
import net.javacrumbs.shedlock.spring.annotation.SchedulerLock;

@Service
@Slf4j
public class BatchJobService {
	
	private BatchJobAuditRepo auditRepo;

	@Autowired
	public BatchJobService(BatchJobAuditRepo auditRepo) {
		super();
		this.auditRepo = auditRepo;
	}
	
	@Scheduled(cron = "0 0 2  * * *")
	@SchedulerLock(name="batchJob", lockAtMostFor = "PT25H")
	public void run() {
		try {
			String instanceId = InetAddress.getLocalHost().getHostName();
			LocalDateTime now = LocalDateTime.now();
			log.info("Batch Job started on instance={} at {}",instanceId,now);
			Thread.sleep(1000);
			auditRepo.save(BatchJobAudit.builder().jobName("batchJob")
					.executedAt(now)
					.instanceId(instanceId)
					.build());
			log.info("Batch job finished on instance={} at={}",instanceId,now);
		} catch (Exception e) {
			log.info("Job Failed..");
			e.printStackTrace();
		}
	}
	

}
