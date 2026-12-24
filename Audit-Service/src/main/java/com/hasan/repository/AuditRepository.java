package com.hasan.repository;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.hasan.document.AuditLog;

@Repository
public interface AuditRepository extends MongoRepository<AuditLog, String> {

	List<AuditLog> findByCustomerId(Long customerId);

	List<AuditLog> findByReferenceId(String referenceId);

	List<AuditLog> findByEventType(String eventType);
}