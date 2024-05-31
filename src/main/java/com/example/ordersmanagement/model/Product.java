package com.example.ordersmanagement.model;
/**
 The Product class represents a product with its associated details.
 It encapsulates product information such as ID, name, price, and stock, providing a structured representation for managing product data.
 @author razvicosma
 @version 1.0
 @since 30.05.2024 */
public class Product {

    private int id;
    private String name;
    private int price;
    private int stock;

    public Product(){}

    public Product(String name, int price, int stock) {
        this.name = name;
        this.price = price;
        this.stock = stock;
    }

    public Product(int id, String name, int price, int stock) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.stock = stock;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }
    @Override
    public String toString(){
        return this.getId() + ". " + this.getName();
    }
}
