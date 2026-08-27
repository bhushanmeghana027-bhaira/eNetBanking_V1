package database;
import java.sql.ResultSet;
import org.testng.Assert;
import org.testng.annotations.Test;
public class CustomerDBTest {
	 @Test
	    public void verifyCustomerDetails() {

	        String query = "SELECT * FROM CUSTOMER WHERE CUSTOMER_ID = 1";

	        ResultSet result = DatabaseUtils.executeQuery(query);

	        try {

	            Assert.assertTrue(result.next(), "Customer does not exist in database");

	            String firstName = result.getString("FIRST_NAME");
	            String lastName = result.getString("LAST_NAME");
	            String phone = result.getString("PHONE");
	            String status = result.getString("STATUS");

	            Assert.assertEquals(firstName, "Meghana");
	            Assert.assertEquals(lastName, "Bhushan");
	            Assert.assertEquals(phone, "9876543210");
	            Assert.assertEquals(status, "ACTIVE");

	            System.out.println("Customer DB validation PASSED!");

	        } catch (Exception e) {

	            Assert.fail("Database validation failed: " + e.getMessage());
	        }
	    }
}
