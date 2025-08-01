package com.anurag.ps.api.controller;

import com.anurag.ps.api.common.PaymentRequest;
import com.anurag.ps.api.model.Payment;
import com.anurag.ps.api.service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/payment")
public class PaymentController {

    @Autowired
    PaymentService service;

    @PostMapping("/doPayment")
    public Payment doPayment( @RequestBody  PaymentRequest request){
        return service.savePayment(request);
    }

    @GetMapping("/allPayment")
    public List<Payment> getAllPaymentDetail(){
        return service.getAllPayment();
    }
    @GetMapping("/{paymentId}")
    public Payment getPaymentById(@PathVariable Long paymentId){
        return service.getPaymentById(paymentId);
    }

}
