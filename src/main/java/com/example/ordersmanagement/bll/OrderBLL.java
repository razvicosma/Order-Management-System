package com.example.ordersmanagement.bll;


import com.example.ordersmanagement.dao.OrderDAO;
import com.example.ordersmanagement.model.Orders;

import java.util.List;

/**
 The OrderBLL class provides business logic for interacting with the OrderDAO class.
 It acts as an intermediary between the data access layer (OrderDAO) and the presentation layer (Controllers).
 @author razvicosma
 @version 1.0
 @since 30.05.2024 */
public class OrderBLL {
    public OrderBLL(){}
   // public static OrderDAO getData(){
     //   return new OrderDAO();
    //}
   public static void insertOrder(Orders order){
       OrderDAO orderDAO = new OrderDAO();
       orderDAO.insert(order);
   }
    public static void updateOrder(Orders order){
        OrderDAO orderDAO = new OrderDAO();
        orderDAO.update(order);
    }

    public static void deleteOrder(Orders order){
        OrderDAO orderDAO = new OrderDAO();
        orderDAO.delete(order);
    }

    public static List<Orders> findOrders(){
        OrderDAO orderDAO = new OrderDAO();
        return orderDAO.findAll();
    }
}
