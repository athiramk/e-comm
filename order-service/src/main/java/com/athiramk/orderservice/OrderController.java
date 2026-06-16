package com.athiramk.orderservice;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;

@RestController
@RequestMapping("/order")
public class OrderController {

    RestClient restClient;

    public OrderController(RestClient restClient) {
        this.restClient = restClient;
    }

    @GetMapping("/{id}")
    public String getOrderById(@PathVariable("id") String id) {

        String response = null;
        response = restClient.get()
                .uri("http://localhost:8082/products/{id}", id)
                .retrieve()
                .body(String.class);

        return "Products in Order " + id + " are " + response;
    }

}