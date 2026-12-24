package com.hasan.service;

import java.util.List;

import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import com.hasan.document.AuditLog;
import com.hasan.repository.AuditRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuditServiceImpl implements AuditService {

	private final AuditRepository repository;

	@Override
	@CacheEvict(cacheNames = { "auditById", "auditByCustomer", "auditByReference",
			"auditByEventType" }, allEntries = true)
	public AuditLog save(AuditLog auditLog) {
		return repository.save(auditLog);
	}

	@Override
	@Cacheable(cacheNames = "auditById", key = "#auditId", unless = "#result == null")
	public AuditLog getAuditById(String auditId) {
		return repository.findById(auditId).orElseThrow(() -> new RuntimeException("Audit Not Found"));
	}

	@Override
	public List<AuditLog> getAllAudits() {
		return repository.findAll();
	}

	@Override
	@Cacheable(cacheNames = "auditByCustomer", key = "#customerId", unless = "#result == null")
	public List<AuditLog> getCustomerAudit(Long customerId) {
		return repository.findByCustomerId(customerId);
	}

	@Override
	@Cacheable(cacheNames = "auditByReference", key = "#referenceId", unless = "#result == null")
	public List<AuditLog> getByReference(String referenceId) {
		return repository.findByReferenceId(referenceId);
	}

	@Override
    @Cacheable(
        cacheNames = "auditByEventType",
        key = "#eventType",
        unless = "#result == null"
    )
    public List<AuditLog> getByEventType(String eventType) {
        return repository.findByEventType(eventType);
    }
}