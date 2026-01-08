package com.aaqil.springboot2databases.order;

import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@org.springframework.stereotype.Service
public class OrderService {

    private final OrderRepository repo;

    public OrderService(OrderRepository repo) {
        this.repo = repo;
    }

    @Transactional(transactionManager = "secondaryTransactionManager")
    public OrderEntity create(CreateOrderRequest req) {
        var o = new OrderEntity();
        o.setCustomerEmail(req.customerEmail());
        o.setAmount(req.amount());
        return repo.save(o);
    }

    @Transactional(transactionManager = "secondaryTransactionManager", readOnly = true)
    public List<OrderEntity> list(String customerEmail) {
        if (customerEmail == null || customerEmail.isBlank()) {
            return repo.findAll();
        }
        return repo.findByCustomerEmail(customerEmail);
    }
}
