package com.hiberus.banking.infrastructure.adapter.out.persistence;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "payment_orders")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PaymentOrderEntity {
    
    @Id
    private String paymentOrderId;
    
    @Column(nullable = false)
    private String instructionIdentification;
    
    @Column(nullable = false)
    private String debtorIban;
    
    @Column(nullable = false)
    private String creditorIban;
    
    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal amount;
    
    @Column(nullable = false)
    private String currency;
    
    private String remittanceInfo;
    
    private LocalDate requestedExecutionDate;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PaymentStatus status;

    @Column(nullable = false)
    private LocalDateTime createdAt;
    
    @Column(nullable = false)
    private LocalDateTime lastUpdate;
    
    public enum PaymentStatus {
        ACCEPTED, SETTLED, PENDING, REJECTED
    }
}