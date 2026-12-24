package com.hasan.DTO;

import java.time.LocalDateTime;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class AuditResponse {

	private String id;

	private String referenceId;

	private String eventType;

	private String serviceName;

	private String status;

	private LocalDateTime createdAt;
}