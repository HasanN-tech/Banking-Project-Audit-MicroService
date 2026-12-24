package com.hasan.kafka;

import java.time.LocalDateTime;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import com.hasan.DTO.LoanEvent;
import com.hasan.document.AuditLog;
import com.hasan.service.AuditService;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class LoanApprovedAuditConsumer {

	private final AuditService auditService;

	@KafkaListener(topics = "loan-approved", groupId = "audit-group")
	public void consume(LoanEvent event) {

		AuditLog log = AuditLog.builder().referenceId(event.getLoanNumber()).serviceName("Loan Service")
				.action("Loan Approved").eventType("LOAN_APPROVED").customerId(event.getCustomerId())
				.amount(event.getAmount()).status(event.getStatus()).createdAt(LocalDateTime.now()).build();

		auditService.save(log);
	}
}