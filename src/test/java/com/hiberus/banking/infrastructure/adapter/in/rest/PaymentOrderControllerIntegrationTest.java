package com.hiberus.banking.infrastructure.adapter.in.rest;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.hiberus.banking.infrastructure.adapter.in.rest.dto.PaymentOrderInitiation;
import com.hiberus.banking.infrastructure.adapter.in.rest.dto.Account;
import com.hiberus.banking.infrastructure.adapter.in.rest.dto.Amount;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureWebMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import java.time.LocalDate;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureWebMvc
@ActiveProfiles("test")
class PaymentOrderControllerIntegrationTest {
    
    @Autowired
    private WebApplicationContext webApplicationContext;
    
    @Autowired
    private ObjectMapper objectMapper;
    
    private MockMvc mockMvc;
    
    @Test
    void shouldInitiatePaymentOrderSuccessfully() throws Exception {
        mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext).build();
        
        // Given
        Account debtorAccount = new Account("EC12DEBTOR");
        Account creditorAccount = new Account("EC98CREDITOR");
        Amount amount = new Amount(100.00, "USD");
        
        PaymentOrderInitiation initiation = new PaymentOrderInitiation(
            "EXT-123", debtorAccount, creditorAccount, amount);
        initiation.setRemittanceInformation("Payment for services");
        initiation.setRequestedExecutionDate(LocalDate.now().plusDays(1));
        
        // When & Then
        mockMvc.perform(post("/payment-initiation/payment-orders")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(initiation)))
                .andExpect(status().isCreated())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.paymentOrderId").exists())
                .andExpect(jsonPath("$.status").value("ACCEPTED"));
    }
    
    @Test
    void shouldReturnBadRequestForInvalidPaymentOrder() throws Exception {
        mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext).build();
        
        // Given - Invalid payment order with null amount
        PaymentOrderInitiation initiation = new PaymentOrderInitiation();
        initiation.setExternalReference("EXT-123");
        Account debtorAccount = new Account("EC12DEBTOR");
        Account creditorAccount = new Account("EC98CREDITOR");
        initiation.setDebtorAccount(debtorAccount);
        initiation.setCreditorAccount(creditorAccount);
        // Missing required amount
        
        // When & Then
        mockMvc.perform(post("/payment-initiation/payment-orders")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(initiation)))
                .andExpect(status().isBadRequest());
    }
    
    @Test
    void shouldGetPaymentOrderSuccessfully() throws Exception {
        mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext).build();
        
        // First create a payment order
        Account debtorAccount = new Account("EC12DEBTOR");
        Account creditorAccount = new Account("EC98CREDITOR");
        Amount amount = new Amount(200.00, "USD");
        
        PaymentOrderInitiation initiation = new PaymentOrderInitiation(
            "EXT-456", debtorAccount, creditorAccount, amount);
        
        String response = mockMvc.perform(post("/payment-initiation/payment-orders")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(initiation)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString();
        
        // Extract payment order ID from response
        String paymentOrderId = objectMapper.readTree(response).get("paymentOrderId").asText();
        
        // Then get the payment order
        mockMvc.perform(get("/payment-initiation/payment-orders/{id}", paymentOrderId))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.paymentOrderId").value(paymentOrderId))
                .andExpect(jsonPath("$.status").value("ACCEPTED"));
    }
    
    @Test
    void shouldReturnNotFoundForNonExistentPaymentOrder() throws Exception {
        mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext).build();
        
        // When & Then
        mockMvc.perform(get("/payment-initiation/payment-orders/{id}", "PO-999"))
                .andExpect(status().isNotFound());
    }
}