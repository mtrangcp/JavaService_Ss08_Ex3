package com.btvn.ss8ex3.service;

import com.btvn.ss8ex3.annotation.RequireManagerApproval;
import com.btvn.ss8ex3.annotation.RequireOtp;
import com.btvn.ss8ex3.model.dto.DomesticPaymentRequest;
import com.btvn.ss8ex3.model.dto.RefundRequest;
import com.btvn.ss8ex3.model.entity.Transaction;
import com.btvn.ss8ex3.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PaymentService {

    private final TransactionRepository transactionRepository;

    @Transactional
    public Transaction processDomesticPayment(DomesticPaymentRequest request) {
        Transaction tx = Transaction.builder()
                .transactionCode("DOM" + UUID.randomUUID().toString().substring(0, 8).toUpperCase())
                .amount(request.getAmount())
                .currency(request.getCurrency())
                .type("DOMESTIC")
                .build();
        return transactionRepository.save(tx);
    }

    @RequireOtp
    @Transactional
    public Transaction processInternationalPayment(DomesticPaymentRequest request) {
        Transaction tx = Transaction.builder()
                .transactionCode("INT" + UUID.randomUUID().toString().substring(0, 8).toUpperCase())
                .amount(request.getAmount())
                .currency(request.getCurrency())
                .type("INTERNATIONAL")
                .build();
        return transactionRepository.save(tx);
    }


    @RequireManagerApproval
    @Transactional
    public Transaction processRefund(RefundRequest request) {
        Transaction tx = Transaction.builder()
                .transactionCode(request.getTransactionCode())
                .amount(request.getAmount())
                .currency("USD")
                .type("REFUND")
                .build();
        return transactionRepository.save(tx);
    }
}