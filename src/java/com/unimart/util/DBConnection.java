package com.unimart.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    // database configuration
    private static final String URL = "jdbc:derby://localhost:1527/unimart_db";
    private static final String USER = "app";
    private static final String PASS = "app";
    private static final String DRIVER = "org.apache.derby.jdbc.ClientDriver";

    // get connection
    public static Connection createConnection() {
        Connection conn = null;
        try {
            Class.forName(DRIVER); // load the driver
            conn = DriverManager.getConnection(URL, USER, PASS); // connect
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
            System.out.println("Database Connection Failed.");
        }
        return conn;
    }
}