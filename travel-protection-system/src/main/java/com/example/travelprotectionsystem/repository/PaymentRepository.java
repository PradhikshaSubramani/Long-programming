package com.example.travelprotectionsystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.travelprotectionsystem.model.Payment;

public interface PaymentRepository
        extends JpaRepository<Payment, Integer> {
}