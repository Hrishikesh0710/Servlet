package com.ty.conn;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ConnectionPool {

    private static final String URL = "jdbc:postgresql://localhost:5432/ServletProject";
    private static final String USER = "postgres";
    private static final String PASSWORD = "Hrishi@0710";
    private static final String DRIVER = "org.postgresql.Driver";

    private static final int POOL_SIZE = 7;
    private static List<Connection> connectionPool = new ArrayList<>();

    static {
        for (int i = 0; i < POOL_SIZE; i++) {
            connectionPool.add(createConnection());
        }
    }

    private static Connection createConnection() {
        Connection connection = null;

        try {
            Class.forName(DRIVER);
            connection = DriverManager.getConnection(URL, USER, PASSWORD);

        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }

        return connection;
    }

    public static Connection giveConnection() {
        if (!connectionPool.isEmpty()) {
            return connectionPool.remove(0);
        } else {
            return createConnection();
        }
    }

    public static void submitConnection(Connection connection) {
        if (connectionPool.size() < POOL_SIZE) {
            connectionPool.add(connection);
        } else {
            try {
                connection.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}
