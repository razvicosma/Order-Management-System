package com.example.ordersmanagement.model;
/**
 The Bill record represents a bill with its associated order ID and price.
 It provides a convenient way to store and access bill information, including the order ID and the total price of the bill.
 @author razvicosma
 @version 1.0
 @since 30.05.2024 */
    public record Bill( int id, int orderID, int price) {
        public Bill(){
            this(-1, -1, -1);
        }

        public Bill(int orderID, int price){
            this(-1, orderID, price);
        }
    }
