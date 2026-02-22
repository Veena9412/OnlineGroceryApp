package com.example.groceryapponline.repository;

import com.example.groceryapponline.model.Customer;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface CustomerRepository extends MongoRepository<Customer, String> {}

