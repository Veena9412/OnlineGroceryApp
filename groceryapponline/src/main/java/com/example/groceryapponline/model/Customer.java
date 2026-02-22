package com.example.groceryapponline.model;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;


@Document(collection = "customers")
public class Customer {
    @Id
    private String id;

    private String name;
    private String email;
    private String address;
    private String phone;

    public Customer(){

    }
    public Customer(String id, String name, String email, String address, String phone){
        this.id=id;
        this.name=name;
        this.email=email;
        this.address=address;
        this.phone=phone;
    }

    // Getters and setters
    public void setId(String id){
        this.id=id;
    }
    public void setName(String name){
        this.name=name;
    }
    public void setEmail(String email){
        this.email=email;
    }

    public void setAddress(String address){
        this.address=address;
    }
    public void setPhone(String phone){
        this.phone=phone;
    }
    public String getId(){
        return id;
    }
    public String getName(){
        return name;
    }
    public String getAddress(){
        return address;
    }
    public String getEmail(){
        return email;
    }
    public String getPhone(){
        return phone;
    }
}

