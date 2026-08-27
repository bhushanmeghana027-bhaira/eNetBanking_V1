package database;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import org.testng.Assert;
import org.testng.annotations.Test;
public class DatabaseTestNG {
	 @Test
	    public void verifyCustomerFromDatabase() {

	        Connection connection = DatabaseConnection.getConnection();

	        try {

	            Statement statement = connection.createStatement();

	            String query = "SELECT * FROM CUSTOMER WHERE CUSTOMER_ID = 1";

	            ResultSet result = statement.executeQuery(query);

	            Assert.assertTrue(result.next(), "Customer was not found in database");

	            String firstName = result.getString("FIRST_NAME");
	            String lastName = result.getString("LAST_NAME");
	            String phone = result.getString("PHONE");
	            String status = result.getString("STATUS");

	            System.out.println("Customer found!");
	            System.out.println("First Name: " + firstName);
	            System.out.println("Last Name: " + lastName);
	            System.out.println("Phone: " + phone);
	            System.out.println("Status: " + status);

	            Assert.assertEquals(firstName, "Meghana");
	            Assert.assertEquals(lastName, "Bhushan");
	            Assert.assertEquals(phone, "9876543210");
	            Assert.assertEquals(status, "ACTIVE");

	            System.out.println("Database validation PASSED!");

	        } catch (SQLException e) {

	            e.printStackTrace();
	            Assert.fail("Database validation failed because of SQL error");

	        }
	    }
}
