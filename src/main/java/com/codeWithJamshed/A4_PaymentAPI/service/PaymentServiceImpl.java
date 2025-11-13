package com.codeWithJamshed.A4_PaymentAPI.service;

import com.codeWithJamshed.A4_PaymentAPI.dto.TransactionRequest;
import com.codeWithJamshed.A4_PaymentAPI.entity.Payment;
import com.codeWithJamshed.A4_PaymentAPI.repository.PaymentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Random;
import java.util.UUID;

@Service
public class PaymentServiceImpl implements PaymentService{

    @Autowired
    private PaymentRepository repository;

    @Override
    public Payment doPayment(TransactionRequest request) {
        Payment payment=new Payment();
        payment.setPaymentTransaction(UUID.randomUUID().toString());
        payment.setPaymentStatus(paymentProcessing());
        Payment response=repository.save(payment);
        return response;
    }

    private String paymentProcessing() {
        return new Random().nextBoolean()?"Success":"Failed";
    }

    @Override
    public List<Payment> getAllPaymentDetails() {
       List<Payment> response = repository.findAll();
        return response;
    }
}
