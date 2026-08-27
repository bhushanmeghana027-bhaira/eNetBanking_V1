package database;

import java.sql.ResultSet;

import org.testng.Assert;
import org.testng.annotations.Test;

public class TransactionDBTest {

    @Test
    public void verifyTransactionDetails() {

        String query = "SELECT * FROM TRANSACTION_HISTORY WHERE TRANSACTION_ID = 1";

        ResultSet result = DatabaseUtils.executeQuery(query);

        try {

            Assert.assertTrue(
                    result.next(),
                    "Transaction does not exist in database"
            );

            int transactionId = result.getInt("TRANSACTION_ID");
            long accountNo = result.getLong("ACCOUNT_NO");
            double amount = result.getDouble("AMOUNT");
            String transactionType = result.getString("TRANSACTION_TYPE");

            Assert.assertEquals(transactionId, 1);
            Assert.assertEquals(accountNo, 100001);
            Assert.assertEquals(amount, 5000.00);
            Assert.assertEquals(transactionType, "DEPOSIT");

            System.out.println("Transaction DB validation PASSED!");

        } catch (Exception e) {

            Assert.fail(
                    "Transaction database validation failed: "
                    + e.getMessage()
            );
        }
    }
}