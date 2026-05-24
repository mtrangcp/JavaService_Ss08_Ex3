package com.btvn.ss8ex3.controller;

import com.btvn.ss8ex3.model.dto.DomesticPaymentRequest;
import com.btvn.ss8ex3.model.dto.RefundRequest;
import com.btvn.ss8ex3.model.entity.Transaction;
import com.btvn.ss8ex3.service.PaymentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping("/domestic")
    public ResponseEntity<Transaction> payDomestic(@Valid @RequestBody DomesticPaymentRequest request) {
        return ResponseEntity.ok(paymentService.processDomesticPayment(request));
    }

    @PostMapping("/international")
    public ResponseEntity<Transaction> payInternational(@Valid @RequestBody DomesticPaymentRequest request) {
        return ResponseEntity.ok(paymentService.processInternationalPayment(request));
    }

    @PostMapping("/refund")
    public ResponseEntity<Transaction> refund(@Valid @RequestBody RefundRequest request) {
        return ResponseEntity.ok(paymentService.processRefund(request));
    }
}