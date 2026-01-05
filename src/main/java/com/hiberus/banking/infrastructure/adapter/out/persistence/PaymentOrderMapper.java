package com.hiberus.banking.infrastructure.adapter.out.persistence;

import com.hiberus.banking.domain.model.PaymentOrder;
import org.springframework.stereotype.Component;

@Component
public class PaymentOrderMapper {
    
    public PaymentOrderEntity toEntity(PaymentOrder paymentOrder) {
        return PaymentOrderEntity.builder()
                .paymentOrderId(paymentOrder.getPaymentOrderId())
                .instructionIdentification(paymentOrder.getInstructionIdentification())
                .debtorIban(paymentOrder.getDebtorIban())
                .creditorIban(paymentOrder.getCreditorIban())
                .amount(paymentOrder.getAmount())
                .currency(paymentOrder.getCurrency())
                .remittanceInfo(paymentOrder.getRemittanceInfo())
                .requestedExecutionDate(paymentOrder.getRequestedExecutionDate())
                .status(PaymentOrderEntity.PaymentStatus.valueOf(paymentOrder.getStatus().name()))
                .createdAt(paymentOrder.getCreatedAt())
                .lastUpdate(paymentOrder.getLastUpdate())
                .build();
    }
    
    public PaymentOrder toDomain(PaymentOrderEntity entity) {
        return PaymentOrder.builder()
                .paymentOrderId(entity.getPaymentOrderId())
                .instructionIdentification(entity.getInstructionIdentification())
                .debtorIban(entity.getDebtorIban())
                .creditorIban(entity.getCreditorIban())
                .amount(entity.getAmount())
                .currency(entity.getCurrency())
                .remittanceInfo(entity.getRemittanceInfo())
                .requestedExecutionDate(entity.getRequestedExecutionDate())
                .status(PaymentOrder.PaymentStatus.valueOf(entity.getStatus().name()))
                .createdAt(entity.getCreatedAt())
                .lastUpdate(entity.getLastUpdate())
                .build();
    }
}