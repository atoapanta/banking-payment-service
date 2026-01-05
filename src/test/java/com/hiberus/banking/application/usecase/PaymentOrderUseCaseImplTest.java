package com.hiberus.banking.application.usecase;

import com.hiberus.banking.application.port.in.PaymentOrderCommand;
import com.hiberus.banking.application.port.out.PaymentOrderRepository;
import com.hiberus.banking.domain.model.PaymentOrder;
import com.hiberus.banking.domain.service.PaymentOrderDomainService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class PaymentOrderUseCaseImplTest {
    
    @Mock
    private PaymentOrderRepository paymentOrderRepository;
    
    @Mock
    private PaymentOrderDomainService paymentOrderDomainService;
    
    private PaymentOrderUseCaseImpl paymentOrderUseCase;
    
    @BeforeEach
    void setUp() {
        paymentOrderUseCase = new PaymentOrderUseCaseImpl(paymentOrderRepository, paymentOrderDomainService);
    }
    
    @Test
    void shouldInitiatePaymentOrderSuccessfully() {
        // Given
        PaymentOrderCommand command = PaymentOrderCommand.builder()
                .instructionIdentification("EXT-123")
                .debtorIban("EC12DEBTOR")
                .creditorIban("EC98CREDITOR")
                .amount(new BigDecimal("100.00"))
                .currency("USD")
                .build();
        
        PaymentOrder domainPaymentOrder = PaymentOrder.builder()
                .paymentOrderId("PO-123")
                .instructionIdentification("EXT-123")
                .debtorIban("EC12DEBTOR")
                .creditorIban("EC98CREDITOR")
                .amount(new BigDecimal("100.00"))
                .currency("USD")
                .status(PaymentOrder.PaymentStatus.ACCEPTED)
                .createdAt(LocalDateTime.now())
                .lastUpdate(LocalDateTime.now())
                .build();
        
        PaymentOrder savedPaymentOrder = PaymentOrder.builder()
                .paymentOrderId("PO-123")
                .instructionIdentification("EXT-123")
                .debtorIban("EC12DEBTOR")
                .creditorIban("EC98CREDITOR")
                .amount(new BigDecimal("100.00"))
                .currency("USD")
                .status(PaymentOrder.PaymentStatus.ACCEPTED)
                .createdAt(LocalDateTime.now())
                .lastUpdate(LocalDateTime.now())
                .build();
        
        when(paymentOrderDomainService.createPaymentOrder(
                command.getInstructionIdentification(),
                command.getDebtorIban(),
                command.getCreditorIban(),
                command.getAmount(),
                command.getCurrency(),
                command.getRemittanceInfo(),
                command.getRequestedExecutionDate()
        )).thenReturn(domainPaymentOrder);
        
        when(paymentOrderRepository.save(any(PaymentOrder.class))).thenReturn(savedPaymentOrder);
        
        // When
        PaymentOrder result = paymentOrderUseCase.initiatePaymentOrder(command);
        
        // Then
        assertThat(result).isNotNull();
        assertThat(result.getPaymentOrderId()).isEqualTo("PO-123");
        assertThat(result.getStatus()).isEqualTo(PaymentOrder.PaymentStatus.ACCEPTED);
    }
    
    @Test
    void shouldGetPaymentOrderSuccessfully() {
        // Given
        String paymentOrderId = "PO-123";
        PaymentOrder paymentOrder = PaymentOrder.builder()
                .paymentOrderId(paymentOrderId)
                .status(PaymentOrder.PaymentStatus.ACCEPTED)
                .build();
        
        when(paymentOrderRepository.findById(paymentOrderId)).thenReturn(Optional.of(paymentOrder));
        
        // When
        PaymentOrder result = paymentOrderUseCase.getPaymentOrder(paymentOrderId);
        
        // Then
        assertThat(result).isNotNull();
        assertThat(result.getPaymentOrderId()).isEqualTo(paymentOrderId);
    }
    
    @Test
    void shouldThrowExceptionWhenPaymentOrderNotFound() {
        // Given
        String paymentOrderId = "PO-999";
        when(paymentOrderRepository.findById(paymentOrderId)).thenReturn(Optional.empty());
        
        // When & Then
        assertThatThrownBy(() -> paymentOrderUseCase.getPaymentOrder(paymentOrderId))
                .isInstanceOf(PaymentOrderNotFoundException.class)
                .hasMessage("Payment order not found: PO-999");
    }
    
    @Test
    void shouldGetPaymentOrderStatusSuccessfully() {
        // Given
        String paymentOrderId = "PO-123";
        PaymentOrder paymentOrder = PaymentOrder.builder()
                .paymentOrderId(paymentOrderId)
                .status(PaymentOrder.PaymentStatus.SETTLED)
                .build();
        
        when(paymentOrderRepository.findById(paymentOrderId)).thenReturn(Optional.of(paymentOrder));
        
        // When
        PaymentOrder.PaymentStatus result = paymentOrderUseCase.getPaymentOrderStatus(paymentOrderId);
        
        // Then
        assertThat(result).isEqualTo(PaymentOrder.PaymentStatus.SETTLED);
    }
}