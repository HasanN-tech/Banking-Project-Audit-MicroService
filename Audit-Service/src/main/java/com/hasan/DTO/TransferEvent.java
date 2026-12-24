package com.hasan.DTO;

import java.math.BigDecimal;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class TransferEvent {

	private String transactionReference;

	private Long customerId;

	private String fromAccount;

	private String toAccount;

	private BigDecimal amount;
}