package com.hasan.kafka;

import java.time.LocalDateTime;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import com.hasan.DTO.TransactionEvent;
import com.hasan.document.AuditLog;
import com.hasan.service.AuditService;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class TransferAuditConsumer {

	private final AuditService auditService;

	@KafkaListener(topics = "money-transfer", groupId = "audit-group")
	public void consume(TransactionEvent event) {

		AuditLog log = AuditLog.builder().referenceId(event.getTransactionReference())
				.serviceName("Transaction Service").action("Transfer").eventType("MONEY_TRANSFER")
				.accountNumber(event.getAccountNumber()).amount(event.getAmount()).status(event.getStatus())
				.customerId(event.getCustomerId()).createdAt(LocalDateTime.now()).build();

		auditService.save(log);
	}
}