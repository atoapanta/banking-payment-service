package com.hiberus.banking.infrastructure.adapter.in.rest;

import com.hiberus.banking.application.port.in.PaymentOrderCommand;
import com.hiberus.banking.application.port.in.PaymentOrderUseCase;
import com.hiberus.banking.domain.model.PaymentOrder;
import com.hiberus.banking.infrastructure.adapter.in.rest.api.PaymentInitiationApi;
import com.hiberus.banking.infrastructure.adapter.in.rest.dto.PaymentOrderInitiation;
import com.hiberus.banking.infrastructure.adapter.in.rest.dto.PaymentOrderResponse;
import com.hiberus.banking.infrastructure.adapter.in.rest.dto.PaymentOrderStatusResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequiredArgsConstructor
public class PaymentOrderController implements PaymentInitiationApi {

    private final PaymentOrderUseCase paymentOrderUseCase;
    private final PaymentOrderRestMapper restMapper;

    @Override
    public ResponseEntity<PaymentOrderResponse> initiatePaymentOrder(PaymentOrderInitiation paymentOrderInitiation) {
        log.debug("Initiating payment order for instruction: {}", paymentOrderInitiation.getExternalReference());
        var command = restMapper.toCommand(paymentOrderInitiation);
        var paymentOrder = paymentOrderUseCase.initiatePaymentOrder(command);
        var response = restMapper.toResponse(paymentOrder);
        
        log.info("Payment order created successfully with ID: {}", response.getPaymentOrderId());
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @Override
    public ResponseEntity<PaymentOrderResponse> getPaymentOrder(String id) {
        log.debug("Retrieving payment order with ID: {}", id);
        var paymentOrder = paymentOrderUseCase.getPaymentOrder(id);
        var response = restMapper.toResponse(paymentOrder);
        
        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<PaymentOrderStatusResponse> getPaymentOrderStatus(String id) {
        log.debug("Checking status for payment order ID: {}", id);
        
        var paymentOrder = paymentOrderUseCase.getPaymentOrder(id);
        var response = new PaymentOrderStatusResponse();
        response.setPaymentOrderId(paymentOrder.getPaymentOrderId());
        response.setStatus(paymentOrder.getStatus().name());
        response.setLastUpdate(paymentOrder.getLastUpdate().atOffset(java.time.ZoneOffset.UTC));
        
        return ResponseEntity.ok(response);
    }
}