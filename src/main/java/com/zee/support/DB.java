package com.zee.support;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DB {

    private static final String HOST = "localhost";
    private static final int PORT = 1433;
    private static final String DB_NAME = "supportdesk";
    private static final String USER = "sa";
    private static final String PASSWORD = "Zeepassword!";

    private static final String URL =
            "jdbc:sqlserver://" + HOST + ":" + PORT +
            ";databaseName=" + DB_NAME +
            ";encrypt=false;trustServerCertificate=true;loginTimeout=5;";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public static void testConnection() {
        try (Connection conn = getConnection()) {
            System.out.println("Connected to SQL Server: " + conn.getMetaData().getDatabaseProductName());
            System.out.println("Database: " + conn.getCatalog());
        } catch (SQLException e) {
            System.out.println("Connection failed:");
            System.out.println(e.getMessage());
        }
    }
}