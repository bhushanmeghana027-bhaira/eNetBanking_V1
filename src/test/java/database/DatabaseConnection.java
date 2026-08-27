package database;

import java.sql.DriverManager;
import java.sql.SQLException;

import java.sql.Connection;

public class DatabaseConnection {
	public static Connection getConnection() {

        String url = "jdbc:mysql://localhost:3306/eNetBanking";
        String username = "root";
        String password = "Test@1234";

        Connection connection = null;

        try {
            connection = DriverManager.getConnection(url, username, password);
            System.out.println("Database connected successfully!");

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return connection;
    }
}
