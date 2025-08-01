package com.anurag.cloud.gateway.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/fallback")
public class FallbackController {

    @GetMapping("/orderFallback")
    public Mono<String> orderServiceFallBack(){
        return Mono.just("Order service is taking too long to respond or is down, Please try again later");
    }


    @GetMapping("/paymentFallback")
    public Mono<String> paymentServiceFallBack(){
        return Mono.just("Payment service is taking too long to respond or is down, Please try again later");
    }

}
