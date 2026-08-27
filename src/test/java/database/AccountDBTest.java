package database;
import java.sql.ResultSet;

import org.testng.Assert;
import org.testng.annotations.Test;
public class AccountDBTest {
	  @Test
	    public void verifyAccountDetails() {

	        String query = "SELECT * FROM ACCOUNT WHERE ACCOUNT_NO = 100001";

	        ResultSet result = DatabaseUtils.executeQuery(query);

	        try {

	            Assert.assertTrue(result.next(), "Account does not exist in database");

	            long accountNo = result.getLong("ACCOUNT_NO");
	            int customerId = result.getInt("CUSTOMER_ID");
	            String accountType = result.getString("ACCOUNT_TYPE");
	            double balance = result.getDouble("BALANCE");

	            Assert.assertEquals(accountNo, 100001);
	            Assert.assertEquals(customerId, 1);
	            Assert.assertEquals(accountType, "SAVINGS");
	            Assert.assertEquals(balance, 50000.00);

	            System.out.println("Account DB validation PASSED!");

	        } catch (Exception e) {

	            Assert.fail("Account database validation failed: " + e.getMessage());
	        }
	    }
	}
