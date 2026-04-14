package com.example.orderservice.service;


import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class OrderService {


    private final RestTemplate restTemplate;
    public OrderService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @CircuitBreaker(name = "paymentService", fallbackMethod = "fallback")
    public String placeOrder() {
        String response = restTemplate.getForObject(
                "http://localhost:8082/payment", String.class
        );

        return response + "| Order Placed";
    }

    public String fallback(Throwable t) {
        System.out.println("Fallback called: "+ t.getMessage());
        return "Payment Service is down, Try Later";
    }

}
