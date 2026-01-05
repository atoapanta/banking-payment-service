package com.hiberus.banking.domain.service;

import com.hiberus.banking.domain.model.PaymentOrder;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class PaymentOrderDomainServiceTest {
    
    private PaymentOrderDomainService paymentOrderDomainService;
    
    @BeforeEach
    void setUp() {
        paymentOrderDomainService = new PaymentOrderDomainService();
    }
    
    @Test
    void shouldCreatePaymentOrderSuccessfully() {
        // Given
        String instructionId = "EXT-123";
        String debtorIban = "EC12DEBTOR";
        String creditorIban = "EC98CREDITOR";
        BigDecimal amount = new BigDecimal("100.00");
        String currency = "USD";
        String remittanceInfo = "Payment for services";
        LocalDate executionDate = LocalDate.now().plusDays(1);
        
        // When
        PaymentOrder result = paymentOrderDomainService.createPaymentOrder(
                instructionId, debtorIban, creditorIban, amount, currency, remittanceInfo, executionDate
        );
        
        // Then
        assertThat(result).isNotNull();
        assertThat(result.getPaymentOrderId()).startsWith("PO-");
        assertThat(result.getInstructionIdentification()).isEqualTo(instructionId);
        assertThat(result.getDebtorIban()).isEqualTo(debtorIban);
        assertThat(result.getCreditorIban()).isEqualTo(creditorIban);
        assertThat(result.getAmount()).isEqualTo(amount);
        assertThat(result.getCurrency()).isEqualTo(currency);
        assertThat(result.getStatus()).isEqualTo(PaymentOrder.PaymentStatus.ACCEPTED);
        assertThat(result.getCreatedAt()).isNotNull();
        assertThat(result.getLastUpdate()).isNotNull();
    }
    
    @Test
    void shouldThrowExceptionWhenDebtorIbanIsNull() {
        // Given
        BigDecimal amount = new BigDecimal("100.00");
        
        // When & Then
        assertThatThrownBy(() -> paymentOrderDomainService.createPaymentOrder(
                "EXT-123", null, "EC98CREDITOR", amount, "USD", "Payment", LocalDate.now()
        )).isInstanceOf(IllegalArgumentException.class)
          .hasMessage("Debtor IBAN cannot be null or empty");
    }
    
    @Test
    void shouldThrowExceptionWhenCreditorIbanIsEmpty() {
        // Given
        BigDecimal amount = new BigDecimal("100.00");
        
        // When & Then
        assertThatThrownBy(() -> paymentOrderDomainService.createPaymentOrder(
                "EXT-123", "EC12DEBTOR", "", amount, "USD", "Payment", LocalDate.now()
        )).isInstanceOf(IllegalArgumentException.class)
          .hasMessage("Creditor IBAN cannot be null or empty");
    }
    
    @Test
    void shouldThrowExceptionWhenAmountIsZero() {
        // When & Then
        assertThatThrownBy(() -> paymentOrderDomainService.createPaymentOrder(
                "EXT-123", "EC12DEBTOR", "EC98CREDITOR", BigDecimal.ZERO, "USD", "Payment", LocalDate.now()
        )).isInstanceOf(IllegalArgumentException.class)
          .hasMessage("Amount must be greater than zero");
    }
}