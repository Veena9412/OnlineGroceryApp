package com.example.groceryapponline.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.groceryapponline.model.GroceryItem;
import com.example.groceryapponline.service.GroceryItemService;

@RestController
@RequestMapping("/items")
public class GroceryItemController {
    private final GroceryItemService service;

    public GroceryItemController(GroceryItemService service) {
        this.service = service;
    }

    @GetMapping
    public List<GroceryItem> getAll() { return service.getAll(); }

    @GetMapping("/{id}")
    public ResponseEntity<GroceryItem> getById(@PathVariable String id) {
        return service.getById(id)
                      .map(ResponseEntity::ok)
                      .orElse(ResponseEntity.notFound().build());
    }
    @PostMapping
    public GroceryItem create(@RequestBody GroceryItem item) { return service.create(item); }

    @PutMapping("/{id}")
    public ResponseEntity<GroceryItem> update(@PathVariable String id, @RequestBody GroceryItem updated) {
        return service.update(id, updated)
                      .map(ResponseEntity::ok)
                      .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        return service.delete(id) ? ResponseEntity.noContent().build()
                                  : ResponseEntity.notFound().build();
    }
}


