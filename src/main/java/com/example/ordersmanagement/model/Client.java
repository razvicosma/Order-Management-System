package com.example.ordersmanagement.model;
/**
 The Client class represents a client with their personal information.
 It encapsulates client details such as ID, name, address, and email, providing a structured representation for managing client data.
 @author razvicosma
 @version 1.0
 @since 30.05.2024 */
public class Client {
    private int id;
    private String name;
    private String address;
    private String email;

    public Client(){}

    public Client(int id, String name, String address, String email) {
        this.id = id;
        this.name = name;
        this.address = address;
        this.email = email;
    }
    public Client(String name, String address, String email) {
        this.name = name;
        this.address = address;
        this.email = email;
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

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
    @Override
    public String toString(){
        return this.getId()+". "+this.getName();
    }
}
