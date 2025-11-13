package com.codeWithJamshed.A4_PaymentAPI.repository;

import com.codeWithJamshed.A4_PaymentAPI.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentRepository extends JpaRepository<Payment,Integer> {
}
