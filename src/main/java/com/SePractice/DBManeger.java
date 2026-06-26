package com.SePractice;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBManeger {
    private static DBManeger maneger;
    private Connection connection;

    public static DBManeger getManeger() {
        if (maneger == null) {
            try {
                maneger = new DBManeger();
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }
        return maneger;
    }

    private DBManeger() throws SQLException {
        connection = DriverManager.getConnection("jdbc:h2:file:./test");
    }

    public Connection getConnection() {
        return connection;
    }
}
