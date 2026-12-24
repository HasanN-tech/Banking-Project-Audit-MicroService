package com.hasan.service;

import java.util.List;

import com.hasan.document.AuditLog;

public interface AuditService {

	AuditLog save(AuditLog auditLog);

	AuditLog getAuditById(String auditId);

	List<AuditLog> getAllAudits();

	List<AuditLog> getCustomerAudit(Long customerId);

	List<AuditLog> getByReference(String referenceId);

	List<AuditLog> getByEventType(String eventType);
}