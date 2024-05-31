package com.example.ordersmanagement.bll;

import com.example.ordersmanagement.dao.BillDAO;
import com.example.ordersmanagement.dao.ClientDAO;
import com.example.ordersmanagement.model.Bill;
import com.example.ordersmanagement.model.Client;

import java.util.List;

/**
 The ClientBLL class provides business logic for interacting with the ClientDAO class.
 It acts as an intermediary between the data access layer (ClientBLL) and the presentation layer (Controllers).
 @author razvicosma
 @version 1.0
 @since 30.05.2024 */
public class ClientBLL {
    public ClientBLL(){}
    //public static ClientDAO getData(){
    //    return new ClientDAO();
    //}
    public static void insertClient(Client client){
        ClientDAO clientDAO = new ClientDAO();
        clientDAO.insert(client);
    }
    public static void updateClient(Client client){
        ClientDAO clientDAO = new ClientDAO();
        clientDAO.update(client);
    }

    public static void deleteClient(Client client){
        ClientDAO clientDAO = new ClientDAO();
        clientDAO.delete(client);
    }

    public static List<Client> findClients(){
        ClientDAO clientDAO = new ClientDAO();
        return clientDAO.findAll();
    }

}
