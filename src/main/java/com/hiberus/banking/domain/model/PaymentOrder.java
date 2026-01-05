package com.hiberus.banking.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PaymentOrder {
    
    private String paymentOrderId;
    private String instructionIdentification;
    private String debtorIban;
    private String creditorIban;
    private BigDecimal amount;
    private String currency;
    private String remittanceInfo;
    private LocalDate requestedExecutionDate;
    private PaymentStatus status;
    private LocalDateTime createdAt;
    private LocalDateTime lastUpdate;
    
    public enum PaymentStatus {
        ACCEPTED, SETTLED, PENDING, REJECTED
    }
    
    public void updateStatus(PaymentStatus newStatus) {
        this.status = newStatus;
        this.lastUpdate = LocalDateTime.now();
    }
}