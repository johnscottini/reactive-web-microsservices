package com.microsservices.order.web;


import com.microsservices.order.service.ProductClient;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final ProductClient productClient;

    public OrderController(ProductClient productClient) {
        this.productClient = productClient;
    }

    @PostMapping("/create/{productId}")
    public Mono<String> createOrder(@PathVariable Long productId) {
        return productClient.getProduct(productId)
                .map(prod -> "Order created for product: " + prod.getName() +
                        ", price: " + prod.getPrice());
    }
}