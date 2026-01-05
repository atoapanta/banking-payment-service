package com.hiberus.banking.application.usecase;

import com.hiberus.banking.application.port.in.PaymentOrderCommand;
import com.hiberus.banking.application.port.in.PaymentOrderUseCase;
import com.hiberus.banking.application.port.out.PaymentOrderRepository;
import com.hiberus.banking.domain.model.PaymentOrder;
import com.hiberus.banking.domain.service.PaymentOrderDomainService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PaymentOrderUseCaseImpl implements PaymentOrderUseCase {
    
    private final PaymentOrderRepository paymentOrderRepository;
    private final PaymentOrderDomainService paymentOrderDomainService;
    
    @Override
    public PaymentOrder initiatePaymentOrder(PaymentOrderCommand command) {
        PaymentOrder paymentOrder = paymentOrderDomainService.createPaymentOrder(
                command.getInstructionIdentification(),
                command.getDebtorIban(),
                command.getCreditorIban(),
                command.getAmount(),
                command.getCurrency(),
                command.getRemittanceInfo(),
                command.getRequestedExecutionDate()
        );
        
        return paymentOrderRepository.save(paymentOrder);
    }
    
    @Override
    public PaymentOrder getPaymentOrder(String paymentOrderId) {
        return paymentOrderRepository.findById(paymentOrderId)
                .orElseThrow(() -> new PaymentOrderNotFoundException("Payment order not found: " + paymentOrderId));
    }
    
    @Override
    public PaymentOrder.PaymentStatus getPaymentOrderStatus(String paymentOrderId) {
        return getPaymentOrder(paymentOrderId).getStatus();
    }
}