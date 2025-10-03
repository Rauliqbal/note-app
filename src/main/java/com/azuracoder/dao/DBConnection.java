
package com.azuracoder.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author Rauliqbal
 */
public class DBConnection {
    private static final String URL ="jdbc:postgresql://localhost:5432/db_note";
    private static final String USER = "postgres";
    private static final String PASSWORD = "postgres";
    
    public static Connection getConnection() {
        Connection conn = null;
        try {
            Class.forName("org.postgres.Driver");
            conn = DriverManager.getConnection(URL,USER,PASSWORD);
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }
        
        return conn;
    }
}
