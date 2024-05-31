package com.example.ordersmanagement.bll;

import com.example.ordersmanagement.dao.ProductDAO;
import com.example.ordersmanagement.model.Product;

import java.util.List;

/**
 The ProductBLL class provides business logic for interacting with the ProductDAO class.
 It acts as an intermediary between the data access layer (ProductDAO) and the presentation layer (Controllers).
 @author razvicosma
 @version 1.0
 @since 30.05.2024 */
public class ProductBLL {
    public ProductBLL(){}
    //public static ProductDAO getData(){
     //   return new ProductDAO();
    //}

    public static void insertProduct(Product product){
        ProductDAO productDAO = new ProductDAO();
        productDAO.insert(product);
    }
    public static void updateProduct(Product product){
        ProductDAO productDAO = new ProductDAO();
        productDAO.update(product);
    }

    public static void deleteProduct(Product product){
        ProductDAO productDAO = new ProductDAO();
        productDAO.delete(product);
    }

    public static List<Product> findProducts(){
        ProductDAO productDAO = new ProductDAO();
        return productDAO.findAll();
    }
}
