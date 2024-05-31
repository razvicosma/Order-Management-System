package com.example.ordersmanagement.bll;

import com.example.ordersmanagement.dao.ClientDAO;
/**
 The ClientBLL class provides business logic for interacting with the ClientDAO class.
 It acts as an intermediary between the data access layer (ClientBLL) and the presentation layer (Controllers).
 @author razvicosma
 @version 1.0
 @since 30.05.2024 */
public class ClientBLL {
    public ClientBLL(){}
    public static ClientDAO getData(){
        return new ClientDAO();
    }

}
