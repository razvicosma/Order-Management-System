package com.example.ordersmanagement.bll;

import com.example.ordersmanagement.dao.OrderDAO;
/**
 The OrderBLL class provides business logic for interacting with the OrderDAO class.
 It acts as an intermediary between the data access layer (OrderDAO) and the presentation layer (Controllers).
 @author razvicosma
 @version 1.0
 @since 30.05.2024 */
public class OrderBLL {
    public OrderBLL(){}
    public static OrderDAO getData(){
        return new OrderDAO();
    }
}
