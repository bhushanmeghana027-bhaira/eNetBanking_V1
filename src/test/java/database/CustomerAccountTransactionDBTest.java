package database;

import java.sql.ResultSet;

import org.testng.Assert;
import org.testng.annotations.Test;

public class CustomerAccountTransactionDBTest {

    @Test
    public void verifyCustomerAccountTransactionRelationship() {

        String query =
                "SELECT " +
                "c.CUSTOMER_ID, " +
                "c.FIRST_NAME, " +
                "c.LAST_NAME, " +
                "a.ACCOUNT_NO, " +
                "a.ACCOUNT_TYPE, " +
                "a.BALANCE, " +
                "t.TRANSACTION_ID, " +
                "t.AMOUNT, " +
                "t.TRANSACTION_TYPE " +
                "FROM CUSTOMER c " +
                "JOIN ACCOUNT a ON c.CUSTOMER_ID = a.CUSTOMER_ID " +
                "JOIN TRANSACTION_HISTORY t ON a.ACCOUNT_NO = t.ACCOUNT_NO " +
                "WHERE c.CUSTOMER_ID = 1";

        ResultSet result = DatabaseUtils.executeQuery(query);

        try {

            Assert.assertTrue(
                    result.next(),
                    "Customer, Account and Transaction relationship not found"
            );

            int customerId = result.getInt("CUSTOMER_ID");
            String firstName = result.getString("FIRST_NAME");
            String lastName = result.getString("LAST_NAME");

            long accountNo = result.getLong("ACCOUNT_NO");
            String accountType = result.getString("ACCOUNT_TYPE");
            double balance = result.getDouble("BALANCE");

            int transactionId = result.getInt("TRANSACTION_ID");
            double amount = result.getDouble("AMOUNT");
            String transactionType = result.getString("TRANSACTION_TYPE");

            Assert.assertEquals(customerId, 1);
            Assert.assertEquals(firstName, "Meghana");
            Assert.assertEquals(lastName, "Bhushan");

            Assert.assertEquals(accountNo, 100001);
            Assert.assertEquals(accountType, "SAVINGS");
            Assert.assertEquals(balance, 50000.00);

            Assert.assertEquals(transactionId, 1);
            Assert.assertEquals(amount, 5000.00);
            Assert.assertEquals(transactionType, "DEPOSIT");

            System.out.println(
                    "Customer -> Account -> Transaction DB validation PASSED!"
            );

        } catch (Exception e) {

            Assert.fail(
                    "Database relationship validation failed: "
                    + e.getMessage()
            );
        }
    }
}