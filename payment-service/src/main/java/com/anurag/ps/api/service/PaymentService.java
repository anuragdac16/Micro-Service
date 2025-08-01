package com.anurag.ps.api.service;

import com.anurag.ps.api.common.PaymentRequest;
import com.anurag.ps.api.model.Payment;
import com.anurag.ps.api.repository.PaymentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Random;

@Service
public class PaymentService {
    @Autowired
    PaymentRepository repo;

    public Payment savePayment(PaymentRequest request){
        Payment payment = getPayment(request);
        return repo.save(payment);
    }

    private Payment getPayment(PaymentRequest request){
        Payment payment =new Payment();
        payment.setStatus(new Random().nextBoolean() ? "success" : "Failure");
        payment.setAmount(request.getAmount());
        payment.setMessage(request.getDescription());
        return payment;
    }

    public List<Payment> getAllPayment() {
        return repo.findAll();
    }

    public Payment getPaymentById(Long paymentId) {
        return repo.findById(paymentId).orElse(new Payment());
    }
}
