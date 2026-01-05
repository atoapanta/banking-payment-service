package com.hiberus.banking.application.port.in;

import com.hiberus.banking.domain.model.PaymentOrder;

public interface PaymentOrderUseCase {
    
    PaymentOrder initiatePaymentOrder(PaymentOrderCommand command);
    
    PaymentOrder getPaymentOrder(String paymentOrderId);
    
    PaymentOrder.PaymentStatus getPaymentOrderStatus(String paymentOrderId);
}