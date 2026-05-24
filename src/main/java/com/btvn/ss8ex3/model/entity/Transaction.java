package com.btvn.ss8ex3.model.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "transactions")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Transaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String transactionCode;
    private Double amount;
    private String currency;
    private String type; // DOMESTIC, INTERNATIONAL, REFUND
}