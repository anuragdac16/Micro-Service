package com.anurag.api.service;

import com.anurag.api.common.OrderRequest;
import com.anurag.api.common.Payment;
import com.anurag.api.common.PaymentRequest;
import com.anurag.api.model.Order;
import com.anurag.api.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service
public class OrderService {

    @Autowired
    OrderRepository repo;

    @Autowired
    RestTemplate restTemplate;


    public Order saveOrder(OrderRequest request){

        Order order = getOrderEntity(request);
        PaymentRequest request1 = new PaymentRequest(request.getAmount(), request.getDescription());
        Payment payment = restTemplate.postForObject("http://PAYMENT-SERVICE/payment/doPayment", request1, Payment.class);
        assert payment != null;
        order.setPaymentStatus(payment.getStatus());
        return repo.save(order);

    }

    private Order getOrderEntity(OrderRequest request) {
        Order order = new Order();
        order.setAmount(request.getAmount());
        order.setDescription(request.getDescription());
        order.setName(request.getName());
        return order;

    }

    public List<Order> getAllOrders() {
        return repo.findAll();
    }
}
