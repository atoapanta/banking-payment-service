package com.hiberus.banking.application.usecase;

public class PaymentOrderNotFoundException extends RuntimeException {
    
    public PaymentOrderNotFoundException(String message) {
        super(message);
    }
}