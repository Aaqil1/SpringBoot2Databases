package com.aaqil.springboot2databases.order;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService service;

    public OrderController(OrderService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public OrderEntity create(@Valid @RequestBody CreateOrderRequest req) {
        return service.create(req);
    }

    @GetMapping
    public List<OrderEntity> list(@RequestParam(required = false) String customerEmail) {
        return service.list(customerEmail);
    }
}
