package com.btvn.ss8ex3.repository;

import com.btvn.ss8ex3.model.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
}
