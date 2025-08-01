package com.anurag.api.controller;

import com.anurag.api.common.OrderRequest;
import com.anurag.api.model.Order;
import com.anurag.api.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/order")
public class OrderController {


    @Autowired
    OrderService service;

    @PostMapping("/saveOrder")
    public Order saveOrder (@RequestBody OrderRequest request){
        return service.saveOrder(request);
    }

    @GetMapping("/orders")
    public List<Order> getOrder (){
        return service.getAllOrders();
    }

}
