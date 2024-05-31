package com.example.ordersmanagement.bll;

import com.example.ordersmanagement.dao.ProductDAO;
/**
 The ProductBLL class provides business logic for interacting with the ProductDAO class.
 It acts as an intermediary between the data access layer (ProductDAO) and the presentation layer (Controllers).
 @author razvicosma
 @version 1.0
 @since 30.05.2024 */
public class ProductBLL {
    public ProductBLL(){}
    public static ProductDAO getData(){
        return new ProductDAO();
    }
}
