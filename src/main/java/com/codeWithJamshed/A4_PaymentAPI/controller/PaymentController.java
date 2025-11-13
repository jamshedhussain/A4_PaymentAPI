package com.codeWithJamshed.A4_PaymentAPI.controller;

import com.codeWithJamshed.A4_PaymentAPI.dto.TransactionRequest;
import com.codeWithJamshed.A4_PaymentAPI.entity.Payment;
import com.codeWithJamshed.A4_PaymentAPI.service.PaymentService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/payment/v1")
public class PaymentController {
    @Autowired
    private PaymentService service;

    private static final Logger log= LoggerFactory.getLogger(PaymentController.class);

    @PostMapping
    public ResponseEntity<Payment> doPayment(@RequestBody TransactionRequest request){
        log.info("Request {} ");
        ResponseEntity<Payment> response= ResponseEntity.status(HttpStatus.CREATED).body(service.doPayment(request));
        log.info("Response {} ",response.getBody().getPaymentId(),response.getBody().getPaymentTransaction(),response.getStatusCode());
        return response;
    }

    @GetMapping
    public ResponseEntity<List<Payment>> getAll(){
        return ResponseEntity.status(HttpStatus.OK).body(service.getAllPaymentDetails());
    }
}
