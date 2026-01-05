package com.hiberus.banking.infrastructure.adapter.in.rest;

import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import static org.assertj.core.api.Assertions.assertThat;

@Slf4j
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ActiveProfiles("test")
@Transactional
class PaymentOrderControllerIT {

    @Autowired
    private TestRestTemplate restTemplate;

    @Test
    @DisplayName("Should return 404 when payment order not found")
    void shouldReturn404WhenPaymentOrderNotFound() {
        var nonExistentId = "non-existent-id";
        
        var response = restTemplate.getForEntity(
            "/payment-initiation/payment-orders/{id}", 
            String.class, 
            nonExistentId
        );
        
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
    }

    @Test
    @DisplayName("Should return 404 when checking status of non-existent payment order")
    void shouldReturn404WhenCheckingStatusOfNonExistentPaymentOrder() {
        var nonExistentId = "invalid-payment-id";
        
        var response = restTemplate.getForEntity(
            "/payment-initiation/payment-orders/{id}/status", 
            String.class, 
            nonExistentId
        );
        
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
    }
}