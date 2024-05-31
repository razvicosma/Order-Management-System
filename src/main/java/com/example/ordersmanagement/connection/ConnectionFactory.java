package com.example.ordersmanagement.connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 The ConnectionFactory class provides a singleton instance and methods for establishing, managing, and closing database connections.
 @author razvicosma
 @version 1.0
 @since 30.05.2024 */
public class ConnectionFactory {

    private static final Logger LOGGER = Logger.getLogger(ConnectionFactory.class.getName());
    private static final String DBURL = "jdbc:postgresql://localhost:5432/management";
    private static final String USER = "postgres";
    private static final String PASS = "DBeaver";

    private static ConnectionFactory singleInstance = new ConnectionFactory();

    private ConnectionFactory() {
    }

    private Connection createConnection() {
        Connection connection = null;
        try {
            connection = DriverManager.getConnection(DBURL, USER, PASS);
        } catch (SQLException e) {
            LOGGER.log(Level.WARNING, "An error occurred while trying to connect to the database");
            e.printStackTrace();
        }
        return connection;
    }

    public static Connection getConnection() {
        return singleInstance.createConnection();
    }

    public static void close(Connection connection) {
        if (connection != null) {
            try {
                connection.close();
            } catch (SQLException e) {
                LOGGER.log(Level.WARNING, "An error occurred while trying to close the connection");
            }
        }
    }

    public static void close(Statement statement) {
        if (statement != null) {
            try {
                statement.close();
            } catch (SQLException e) {
                LOGGER.log(Level.WARNING, "An error occurred while trying to close the statement");
            }
        }
    }

    public static void close(ResultSet resultSet) {
        if (resultSet != null) {
            try {
                resultSet.close();
            } catch (SQLException e) {
                LOGGER.log(Level.WARNING, "An error occurred while trying to close the ResultSet");
            }
        }
    }
    public static void close(Connection connection, Statement statement, ResultSet resultSet) {
        ConnectionFactory.close(connection);
        ConnectionFactory.close(statement);
        ConnectionFactory.close(resultSet);
    }
}

