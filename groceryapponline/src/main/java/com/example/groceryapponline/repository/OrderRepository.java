package com.example.groceryapponline.repository;

import com.example.groceryapponline.model.Order;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface OrderRepository extends MongoRepository<Order, String> {}

