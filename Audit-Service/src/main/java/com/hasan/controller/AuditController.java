package com.hasan.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hasan.document.AuditLog;
import com.hasan.service.AuditService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/audit")
@RequiredArgsConstructor
public class AuditController {

	private final AuditService auditService;

	@GetMapping("/all")
	public ResponseEntity<List<AuditLog>> getAllAudits() {

		return ResponseEntity.ok(auditService.getAllAudits());
	}

	@GetMapping("/{auditId}")
	public ResponseEntity<AuditLog> getAuditById(@PathVariable String auditId) {

		return ResponseEntity.ok(auditService.getAuditById(auditId));
	}

	@GetMapping("/customer/{customerId}")
	public ResponseEntity<List<AuditLog>> getCustomerAudit(@PathVariable Long customerId) {

		return ResponseEntity.ok(auditService.getCustomerAudit(customerId));
	}

	@GetMapping("/reference/{referenceId}")
	public ResponseEntity<List<AuditLog>> getByReference(@PathVariable String referenceId) {

		return ResponseEntity.ok(auditService.getByReference(referenceId));
	}

	@GetMapping("/event/{eventType}")
	public ResponseEntity<List<AuditLog>> getByEventType(@PathVariable String eventType) {

		return ResponseEntity.ok(auditService.getByEventType(eventType));
	}
}