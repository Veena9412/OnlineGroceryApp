package com.example.groceryapponline.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;
import java.util.List;

@Document(collection = "orders")
public class Order {
    @Id
    private String id;

    private String customerId;       // reference to Customer
    private List<String> itemIds;    // references to GroceryItem
    private LocalDate orderDate;
    private double totalPrice;

    
    public Order() {}

    // All-args constructor
    public Order(String id, String customerId, List<String> itemIds, LocalDate orderDate, double totalPrice) {
        this.id = id;
        this.customerId = customerId;
        this.itemIds = itemIds;
        this.orderDate = orderDate;
        this.totalPrice = totalPrice;
    }

    // Getters and setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getCustomerId() { return customerId; }
    public void setCustomerId(String customerId) { this.customerId = customerId; }

    public List<String> getItemIds() { return itemIds; }
    public void setItemIds(List<String> itemIds) { this.itemIds = itemIds; }

    public LocalDate getOrderDate() { return orderDate; }
    public void setOrderDate(LocalDate orderDate) { this.orderDate = orderDate; }

    public double getTotalPrice() { return totalPrice; }
    public void setTotalPrice(double totalPrice) { this.totalPrice = totalPrice; }


}

