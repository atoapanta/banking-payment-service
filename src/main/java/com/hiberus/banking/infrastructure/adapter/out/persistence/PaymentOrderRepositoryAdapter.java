package com.hiberus.banking.infrastructure.adapter.out.persistence;

import com.hiberus.banking.application.port.out.PaymentOrderRepository;
import com.hiberus.banking.domain.model.PaymentOrder;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@Primary
@RequiredArgsConstructor
public class PaymentOrderRepositoryAdapter implements PaymentOrderRepository {
    
    private final PaymentOrderJpaRepository jpaRepository;
    private final PaymentOrderMapper mapper;
    
    @Override
    public PaymentOrder save(PaymentOrder paymentOrder) {
        PaymentOrderEntity entity = mapper.toEntity(paymentOrder);
        PaymentOrderEntity savedEntity = jpaRepository.save(entity);
        return mapper.toDomain(savedEntity);
    }
    
    @Override
    public Optional<PaymentOrder> findById(String paymentOrderId) {
        return jpaRepository.findById(paymentOrderId)
                .map(mapper::toDomain);
    }
}