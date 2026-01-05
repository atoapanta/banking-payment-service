package com.hiberus.banking.infrastructure.adapter.in.rest;

import com.hiberus.banking.application.port.in.PaymentOrderCommand;
import com.hiberus.banking.domain.model.PaymentOrder;
import com.hiberus.banking.infrastructure.adapter.in.rest.dto.PaymentOrderInitiation;
import com.hiberus.banking.infrastructure.adapter.in.rest.dto.PaymentOrderResponse;
import org.springframework.stereotype.Component;

@Component
public class PaymentOrderRestMapper {
    
    public PaymentOrderCommand toCommand(PaymentOrderInitiation initiation) {
        return PaymentOrderCommand.builder()
                .instructionIdentification(initiation.getExternalReference())
                .debtorIban(initiation.getDebtorAccount().getIban())
                .creditorIban(initiation.getCreditorAccount().getIban())
                .amount(java.math.BigDecimal.valueOf(initiation.getInstructedAmount().getAmount()))
                .currency(initiation.getInstructedAmount().getCurrency())
                .remittanceInfo(initiation.getRemittanceInformation())
                .requestedExecutionDate(initiation.getRequestedExecutionDate())
                .build();
    }
    
    public PaymentOrderResponse toResponse(PaymentOrder paymentOrder) {
        PaymentOrderResponse response = new PaymentOrderResponse();
        response.setPaymentOrderId(paymentOrder.getPaymentOrderId());
        response.setStatus(PaymentOrderResponse.StatusEnum.fromValue(paymentOrder.getStatus().name()));
        return response;
    }
}