package org.example.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class DatabaseConnection {

    public static Connection getConnection() throws SQLException {
        String url = "jdbc:postgresql://localhost:5432/User_Registration_Application_db";
        String username = "postgres";
        String password = "0000";

        return DriverManager.getConnection(url, username, password);
    }
}