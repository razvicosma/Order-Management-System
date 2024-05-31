package com.example.ordersmanagement.bll;

import com.example.ordersmanagement.dao.BillDAO;
import com.example.ordersmanagement.model.Bill;

/**
 The BillBLL class provides business logic for interacting with the BillDAO class.
 It acts as an intermediary between the data access layer (BillDAO) and the presentation layer (Controllers).
@author razvicosma
@version 1.0
@since 30.05.2024 */
public class BillBLL {
    public BillBLL(){}
    //public static BillDAO getData(){
       // return new BillDAO();
    //}
    public static void insertBill(Bill bill){
        BillDAO billDAO = new BillDAO();
        billDAO.insert(bill);
    }
}
