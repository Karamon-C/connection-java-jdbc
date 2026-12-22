package org.karamon.java.jdbc.productos.features.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionDataBase {
    private static final String URL = "jdbc:mysql://localhost:3306/java_curso?serverTimezone=Europe/Madrid";
    private static final String USER_NAME = "root";
    private static final String PASSWORD = "Guinea@&_";
    private static  Connection connection;

    public static Connection getInstance() throws SQLException {
        if (connection == null){
            connection = DriverManager.getConnection(URL,USER_NAME,PASSWORD);
        }
        return connection;
    }
}
