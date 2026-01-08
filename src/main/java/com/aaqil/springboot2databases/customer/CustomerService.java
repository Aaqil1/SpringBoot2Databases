package com.aaqil.springboot2databases.customer;

import org.springframework.http.HttpStatus;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.ErrorResponseException;

import java.net.URI;
import java.util.List;

@org.springframework.stereotype.Service
public class CustomerService {

    private final CustomerRepository repo;

    public CustomerService(CustomerRepository repo) {
        this.repo = repo;
    }

    @Transactional(transactionManager = "primaryTransactionManager")
    public Customer create(CreateCustomerRequest req) {
        if (repo.findByEmail(req.email()).isPresent()) {
            var pd = org.springframework.http.ProblemDetail.forStatus(HttpStatus.CONFLICT);
            pd.setTitle("Email already exists");
            pd.setType(URI.create("https://example.com/problems/customer/email-exists"));
            pd.setDetail("A customer with this email already exists.");
            throw new ErrorResponseException(HttpStatus.CONFLICT, pd, null);
        }
        var c = new Customer();
        c.setName(req.name());
        c.setEmail(req.email());
        return repo.save(c);
    }

    @Transactional(transactionManager = "primaryTransactionManager", readOnly = true)
    public List<Customer> list() {
        return repo.findAll();
    }
}
