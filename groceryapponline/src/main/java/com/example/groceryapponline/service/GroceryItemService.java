package com.example.groceryapponline.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.groceryapponline.model.GroceryItem;
import com.example.groceryapponline.repository.GroceryItemRepository;

@Service
public class GroceryItemService {
    private final GroceryItemRepository repo;

    public GroceryItemService(GroceryItemRepository repo) {
        this.repo = repo;
    }

    public List<GroceryItem> getAll() { return repo.findAll(); }
    public Optional<GroceryItem> getById(String id) { return repo.findById(id); }
    public GroceryItem create(GroceryItem item) { return repo.save(item); }
    public Optional<GroceryItem> update(String id, GroceryItem updated) {
        return repo.findById(id).map(i -> {
            i.setName(updated.getName());
            i.setCategory(updated.getCategory());
            i.setPrice(updated.getPrice());
            i.setQuantity(updated.getQuantity());
            return repo.save(i);
        });
    }
    public boolean delete(String id) {
        return repo.findById(id).map(i -> {
            repo.delete(i);
            return true;
        }).orElse(false);
    }
}


