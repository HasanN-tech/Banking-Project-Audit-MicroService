package com.hasan.document;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Document(collection = "audit_logs")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AuditLog implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = -2932154975248180590L;

	@Id
	private String id;

	private String referenceId;

	private String serviceName;

	private String action;

	private String eventType;

	private Long customerId;

	private String accountNumber;

	private BigDecimal amount;

	private String status;

	private String remarks;

	private LocalDateTime createdAt;
}