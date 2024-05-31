package com.example.ordersmanagement.dao;

import java.beans.PropertyDescriptor;
import java.lang.reflect.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

import com.example.ordersmanagement.connection.ConnectionFactory;
/**
 The AbstractDAO class is an abstract data access object (DAO) providing generic CRUD (Create, Read, Update, Delete) operations for database entities.
 It uses reflection to dynamically generate SQL queries based on the entity type, simplifying database interaction.
 @author razvicosma
 @version 1.0
 @since 30.05.2024 */
public class AbstractDAO<T> {
    protected static final Logger LOGGER = Logger.getLogger(AbstractDAO.class.getName());

    private final Class<T> type;

    @SuppressWarnings("unchecked")
    public AbstractDAO() {
        this.type = (Class<T>) ((ParameterizedType) getClass().getGenericSuperclass()).getActualTypeArguments()[0];

    }

    private String createSelectQuery(String field) {
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT ");
        sb.append(" * ");
        sb.append(" FROM ");
        sb.append(type.getSimpleName());
        if (field != null)
            sb.append(" WHERE " + field + " =?");
        return sb.toString();
    }
    public String createInsertQuery() {
        StringBuilder sb = new StringBuilder();
        sb.append("INSERT INTO ");
        sb.append(type.getSimpleName());
        sb.append(" (");
        for (Field field : type.getDeclaredFields()) {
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
        for (Field field : type.getDeclaredFields()) {
            if(field.getName().equals("id"))
                continue;
            sb.append("?, ");
        }
        sb.delete(sb.length() -2, sb.length());
        sb.append(");");
        return sb.toString();
    }

    public String createUpdateQuery() {
        StringBuilder sb = new StringBuilder();
        sb.append("UPDATE ");
        sb.append(type.getSimpleName());
        sb.append(" SET ");
        for (Field field : type.getDeclaredFields()) {
            String fieldName = field.getName();
            if (fieldName.equals("id")) {
                continue;
            }
            sb.append(fieldName);
            sb.append(" = ?, ");
        }
        sb.delete(sb.length() - 2, sb.length());
        sb.append(" WHERE id = ?;");

        return sb.toString();
    }

    public String createDeleteQuery() {
        StringBuilder sb = new StringBuilder();
        sb.append("DELETE FROM ");
        sb.append(type.getSimpleName());
        sb.append(" WHERE id = ?;");
        return sb.toString();
    }

    public List<T> findAll() {
        Connection connection = null;
        PreparedStatement statement = null;
        ResultSet resultSet = null;
        String query = createSelectQuery(null);
        try {
            connection = ConnectionFactory.getConnection();
            statement = connection.prepareStatement(query);
            resultSet = statement.executeQuery();

            return createObjects(resultSet);
        } catch (SQLException e) {
            LOGGER.log(Level.WARNING, type.getName() + "DAO:findAll " + e.getMessage());
        } finally {
            ConnectionFactory.close(connection,statement,resultSet);
        }
        return null;
    }

    public T findById(int id) {
        Connection connection = null;
        PreparedStatement statement = null;
        ResultSet resultSet = null;
        String query = createSelectQuery("id");
        try {
            connection = ConnectionFactory.getConnection();
            statement = connection.prepareStatement(query);
            statement.setInt(1, id);
            resultSet = statement.executeQuery();

            return createObjects(resultSet).get(0);
        } catch (SQLException e) {
            LOGGER.log(Level.WARNING, type.getName() + "DAO:findById " + e.getMessage());
        } finally {
            ConnectionFactory.close(connection,statement,resultSet);
        }
        return null;
    }

    private List<T> createObjects(ResultSet resultSet) {
        List<T> list = new ArrayList<T>();
        Constructor[] constructors = type.getDeclaredConstructors();
        Constructor constructor = null;
        for (int i = 0; i < constructors.length; i++) {
            constructor = constructors[i];
            if ( constructor.getGenericParameterTypes().length == 0)
                break;
        }
        try {
            while (resultSet.next()) {
                 constructor.setAccessible(true);
                T instance = (T)constructor.newInstance();
                for (Field field : type.getDeclaredFields()) {
                    String fieldName = field.getName();
                    Object value = resultSet.getObject(fieldName);
                    PropertyDescriptor propertyDescriptor = new PropertyDescriptor(fieldName, type);
                    Method method = propertyDescriptor.getWriteMethod();
                    method.invoke(instance, value);
                }
                list.add(instance);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public void insert(T t) {
        Connection connection = null;
        PreparedStatement statement = null;
        ResultSet resultSet = null;
        String query = createInsertQuery();
        try {
            connection = ConnectionFactory.getConnection();
            statement = connection.prepareStatement(query);
            int i = 1;
            for(Field field : type.getDeclaredFields()) {
                field.setAccessible(true);
                if(field.getName().equals("id"))
                    continue;
                statement.setObject(i,field.get(t));
                i++;
            }
            int rowsAffected = statement.executeUpdate();
        } catch (SQLException e) {
            LOGGER.log(Level.WARNING, type.getName() + "DAO:insert " + e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
        }
        finally {
            ConnectionFactory.close(connection,statement,resultSet);
        }
    }

    public void update(T t) {
        Connection connection = null;
        PreparedStatement statement = null;
        ResultSet resultSet = null;
        String query = createUpdateQuery();
        try {
            connection = ConnectionFactory.getConnection();
            statement = connection.prepareStatement(query);
            int i = 1;
            for(Field field : type.getDeclaredFields()) {
                field.setAccessible(true);
                if(field.getName().equals("id"))
                    continue;
                statement.setObject(i,field.get(t)); //set updated fields
                i++;
            }
            for(Field field : type.getDeclaredFields()) {
                field.setAccessible(true);
                if (field.getName().equals("id"))
                    statement.setObject(i,field.get(t)); //set where=id clause
            }
            int rowsAffected = statement.executeUpdate();
        } catch (SQLException e) {
            LOGGER.log(Level.WARNING, type.getName() + "DAO:update " + e.getMessage());
        } catch (Exception e) {e.printStackTrace();}
        finally {ConnectionFactory.close(connection,statement,resultSet);}
    }

    public void delete(T t) {
        Connection connection = null;
        PreparedStatement statement = null;
        ResultSet resultSet = null;
        String query = createDeleteQuery();
        try {
            connection = ConnectionFactory.getConnection();
            statement = connection.prepareStatement(query);
            for(Field field : type.getDeclaredFields()) {
                field.setAccessible(true);
                if (field.getName().equals("id"))
                    statement.setObject(1,field.get(t)); //set where=id clause
            }
            int rowsAffected = statement.executeUpdate();
        } catch (SQLException e) {
            LOGGER.log(Level.WARNING, type.getName() + "DAO:delete " + e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
        }
        finally {
            ConnectionFactory.close(connection,statement,resultSet);
        }
    }
}