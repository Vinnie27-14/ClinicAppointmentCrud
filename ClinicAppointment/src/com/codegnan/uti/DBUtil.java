package com.codegnan.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBUtil {

	static final String driver_name="com.mysql.cj.jdbc.Driver";
    private static final String URL = "jdbc:mysql://localhost:3306/jfs30_32";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "Vinnie@2003";

    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver"); // MySQL Driver Loading
        } catch (ClassNotFoundException e) {
            System.out.println("Driver not found: " + e.getMessage());
        }
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USERNAME, PASSWORD);
    }
}