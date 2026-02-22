package com.example.groceryapponline.service;
import com.example.groceryapponline.model.Customer;
import com.example.groceryapponline.repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CustomerService {
    private final CustomerRepository repo;

    public CustomerService(CustomerRepository repo) {
        this.repo = repo;
    }

    public List<Customer> getAll() { return repo.findAll(); }

    public Optional<Customer> getById(String id) { return repo.findById(id); }
    public Customer create(Customer customer) { return repo.save(customer); }

    public Optional<Customer> update(String id, Customer updated) {
        return repo.findById(id).map(c -> {
            c.setName(updated.getName());
            c.setEmail(updated.getEmail());
            c.setAddress(updated.getAddress());
            c.setPhone(updated.getPhone());
            return repo.save(c);
        });
    }

    public boolean delete(String id) {
        return repo.findById(id).map(c -> {
            repo.delete(c);
            return true;
        }).orElse(false);
    }
}

