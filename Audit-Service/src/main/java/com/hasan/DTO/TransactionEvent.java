package com.hasan.DTO;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TransactionEvent {

    private String transactionReference;

    private String accountNumber;

    private BigDecimal amount;
    
    private Long customerId;

    private String transactionType;

    private String status;
}