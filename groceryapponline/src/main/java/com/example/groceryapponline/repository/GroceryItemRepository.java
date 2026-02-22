package com.example.groceryapponline.repository;

import com.example.groceryapponline.model.GroceryItem;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface GroceryItemRepository extends MongoRepository<GroceryItem, String> {}

