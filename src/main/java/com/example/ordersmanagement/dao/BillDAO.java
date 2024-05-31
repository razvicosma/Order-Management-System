package com.example.ordersmanagement.dao;

import com.example.ordersmanagement.connection.ConnectionFactory;
import com.example.ordersmanagement.model.Bill;

import java.lang.reflect.Field;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
/**
 The BillDAO class provides data access functionality for managing Bill entities in the database.
 Specifically, this class focuses on inserting new bills into the database.
 @author razvicosma
 @version 1.0
 @since 30.05.2024 */
public class BillDAO {
    public BillDAO(){

    }

    public String createInsertQuery() {
        StringBuilder sb = new StringBuilder();
        sb.append("INSERT INTO ");
        sb.append("Log");
        sb.append(" (");
        for (Field field : Bill.class.getDeclaredFields()) {
            String fieldName = field.getName();
            if(fieldName.equals("id"))
                continue;
            sb.append(fieldName);
            sb.append(", ");
        }
        sb.delete(sb.length() -2, sb.length());
        sb.append(") ");
        sb.append("VALUES");
        sb.append(" (");
        for (Field field : Bill.class.getDeclaredFields()) {
            if(field.getName().equals("id"))
                continue;
            sb.append("?, ");
        }
        sb.delete(sb.length() -2, sb.length());
        sb.append(");");
        return sb.toString();
    }
    public void insert(Bill bill) {
        Connection connection = null;
        PreparedStatement statement = null;
        ResultSet resultSet = null;
        String query = createInsertQuery();
        try {
            connection = ConnectionFactory.getConnection();
            statement = connection.prepareStatement(query);
            int i = 1;
            for(Field field : Bill.class.getDeclaredFields()) {
                field.setAccessible(true);
                if(field.getName().equals("id"))
                    continue;
                statement.setObject(i,field.get(bill));
                i++;
            }
            int rowsAffected = statement.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
        finally {
            ConnectionFactory.close(connection,statement,resultSet);
        }
    }
}
