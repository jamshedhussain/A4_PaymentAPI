package com.codeWithJamshed.A4_PaymentAPI.service;

import com.codeWithJamshed.A4_PaymentAPI.dto.TransactionRequest;
import com.codeWithJamshed.A4_PaymentAPI.entity.Payment;

import java.util.List;

public interface PaymentService {

    public Payment doPayment(TransactionRequest request);
    public List<Payment> getAllPaymentDetails();
}
