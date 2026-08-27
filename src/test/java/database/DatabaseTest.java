package database;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseTest {
	   public static void main(String[] args) {

	        Connection connection = DatabaseConnection.getConnection();

	        try {

	            Statement statement = connection.createStatement();

	            String query = "SELECT * FROM CUSTOMER WHERE CUSTOMER_ID = 1";

	            ResultSet result = statement.executeQuery(query);

	            if (result.next()) {

	                System.out.println("Customer found!");

	                String firstName = result.getString("FIRST_NAME");

	                System.out.println("Customer ID: " + result.getInt("CUSTOMER_ID"));
	                System.out.println("First Name: " + firstName);
	                System.out.println("Last Name: " + result.getString("LAST_NAME"));
	                System.out.println("Phone: " + result.getString("PHONE"));
	                System.out.println("Status: " + result.getString("STATUS"));

	                if (firstName.equals("Meghana")) {
	                    System.out.println("PASS: First name matches");
	                } else {
	                    System.out.println("FAIL: First name does not match");
	                }

	            } else {

	                System.out.println("Customer not found!");
	            }

	        } catch (SQLException e) {

	            e.printStackTrace();
	        }
	    }
}
