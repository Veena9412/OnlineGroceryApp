package com.example.groceryapponline.service;



import org.springframework.stereotype.Service;

import com.example.groceryapponline.model.GroceryItem;
import com.example.groceryapponline.model.Order;
import com.example.groceryapponline.repository.CustomerRepository;
import com.example.groceryapponline.repository.GroceryItemRepository;
import com.example.groceryapponline.repository.OrderRepository;

import java.util.List;
import java.util.Optional;

@Service
public class OrderService {
    private final OrderRepository repo;
    private final CustomerRepository customerRepo;
    private final GroceryItemRepository itemRepo;

    public OrderService(OrderRepository repo, CustomerRepository customerRepo, GroceryItemRepository itemRepo) {
        this.repo = repo;
        this.customerRepo = customerRepo;
        this.itemRepo = itemRepo;
    }

    public List<Order> getAll() {
        return repo.findAll();
    }
    public Optional<Order> getById(String id) {
        return repo.findById(id);
    }

    public Order create(Order order) {
        // validate customer
        if (order.getCustomerId() != null) {
            customerRepo.findById(order.getCustomerId())
                .orElseThrow(() -> new RuntimeException("Customer not found"));
        }

        // validate items
        if (order.getItemIds() != null) {
            order.setItemIds(order.getItemIds().stream()
                .map(itemId -> itemRepo.findById(itemId)
                    .orElseThrow(() -> new RuntimeException("Item not found"))
                    .getId())
                .toList());
        }
        order.setOrderDate(java.time.LocalDate.now());

        // calculate total price
        double total = order.getItemIds().stream()
            .map(itemId -> itemRepo.findById(itemId)
                .map(GroceryItem::getPrice)
                .orElse(0.0))
            .mapToDouble(Double::doubleValue)
            .sum();

        order.setTotalPrice(total);

        return repo.save(order);
    }
    public Optional<Order> update(String id, Order updated) {
        return repo.findById(id).map(o -> {
            o.setCustomerId(updated.getCustomerId());
            o.setItemIds(updated.getItemIds());
            o.setOrderDate(updated.getOrderDate());
            o.setTotalPrice(updated.getTotalPrice());
            return repo.save(o);
        });
    }

    public boolean delete(String id) {
        return repo.findById(id).map(o -> {
            repo.delete(o);
            return true;
        }).orElse(false);
    }
}



