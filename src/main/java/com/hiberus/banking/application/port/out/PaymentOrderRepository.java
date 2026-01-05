package com.hiberus.banking.application.port.out;

import com.hiberus.banking.domain.model.PaymentOrder;

import java.util.Optional;

public interface PaymentOrderRepository {
    
    PaymentOrder save(PaymentOrder paymentOrder);
    
    Optional<PaymentOrder> findById(String paymentOrderId);
}