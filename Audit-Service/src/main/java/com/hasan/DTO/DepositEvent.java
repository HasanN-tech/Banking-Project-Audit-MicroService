package com.hasan.DTO;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DepositEvent {

    private String transactionReference;

    private Long customerId;

    private String accountNumber;

    private BigDecimal amount;

    private LocalDateTime transactionDate;
}