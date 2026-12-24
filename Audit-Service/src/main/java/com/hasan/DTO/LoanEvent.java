package com.hasan.DTO;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class LoanEvent {

	private String eventType;

	private String loanNumber;

	private Long customerId;

	private BigDecimal amount;

	private String status;

	private LocalDateTime eventTime;
}
