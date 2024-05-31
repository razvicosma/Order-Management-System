package com.example.ordersmanagement.model;
/**
 The Orders class represents an order with its associated details.
 It encapsulates order information such as ID, quantity, client ID, and product ID, providing a structured representation for managing order data.
 @author razvicosma
 @version 1.0
 @since 30.05.2024 */
public class Orders {
    private int id;
    private int quantity;
    private int clientID;
    private int productID;

    public Orders(){}

    public Orders(int quantity, int clientID, int productID) {
        this.quantity = quantity;
        this.clientID = clientID;
        this.productID = productID;
    }

    public Orders(int id, int quantity, int clientID, int productID) {
        this.id = id;
        this.quantity = quantity;
        this.clientID = clientID;
        this.productID = productID;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public int getClientID() {
        return clientID;
    }

    public void setClientID(int clientID) {
        this.clientID = clientID;
    }

    public int getProductID() {
        return productID;
    }

    public void setProductID(int productID) {
        this.productID = productID;
    }
}

