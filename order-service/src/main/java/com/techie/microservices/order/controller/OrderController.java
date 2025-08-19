package com.techie.microservices.order.controller;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
@RequiredArgsConstructor
public class OrderController {

    private final RestTemplate restTemplate;

    @GetMapping("/order")
    public String placeOrder() {
        // Call INVENTORY-SERVICE via Eureka
        String response = restTemplate.getForObject(
                "http://INVENTORY-SERVICE/api/inventory", String.class);

        return "📦 Order placed successfully -> " + response;
    }
}
