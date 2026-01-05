package com.hiberus.banking.domain.service;

import com.hiberus.banking.domain.model.PaymentOrder;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.UUID;

@Component
public class PaymentOrderDomainService {
    
    public PaymentOrder createPaymentOrder(String instructionIdentification, 
                                         String debtorIban, 
                                         String creditorIban, 
                                         java.math.BigDecimal amount, 
                                         String currency, 
                                         String remittanceInfo, 
                                         java.time.LocalDate requestedExecutionDate) {
        
        validatePaymentOrder(debtorIban, creditorIban, amount);
        
        return PaymentOrder.builder()
                .paymentOrderId(generatePaymentOrderId())
                .instructionIdentification(instructionIdentification)
                .debtorIban(debtorIban)
                .creditorIban(creditorIban)
                .amount(amount)
                .currency(currency)
                .remittanceInfo(remittanceInfo)
                .requestedExecutionDate(requestedExecutionDate)
                .status(PaymentOrder.PaymentStatus.ACCEPTED)
                .createdAt(LocalDateTime.now())
                .lastUpdate(LocalDateTime.now())
                .build();
    }
    
    private void validatePaymentOrder(String debtorIban, String creditorIban, java.math.BigDecimal amount) {
        if (debtorIban == null || debtorIban.trim().isEmpty()) {
            throw new IllegalArgumentException("Debtor IBAN cannot be null or empty");
        }
        if (creditorIban == null || creditorIban.trim().isEmpty()) {
            throw new IllegalArgumentException("Creditor IBAN cannot be null or empty");
        }
        if (amount == null || amount.compareTo(java.math.BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero");
        }
    }
    
    private String generatePaymentOrderId() {
        return "PO-" + UUID.randomUUID().toString();
    }
}