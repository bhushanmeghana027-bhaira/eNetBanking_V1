package com.eNetBanking.testCases;

import java.time.Duration;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.eNetBanking.pageObjects.AccountsOverviewPage;
import com.eNetBanking.pageObjects.BillPayPage;
import com.eNetBanking.pageObjects.FindTransactionPage;
import com.eNetBanking.pageObjects.LogOutClass;
import com.eNetBanking.pageObjects.LoginPage;
import com.eNetBanking.pageObjects.OpenNewAccPage;
import com.eNetBanking.pageObjects.RequestLoanPage;
import com.eNetBanking.pageObjects.TransferFundsPage;
import com.eNetBanking.pageObjects.UpdateProfilePage;

public class TC_E2E_BankingFlow_004  extends BaseClass{
	 static String checkingBalanceBefore;
	 static String savingsBalanceBefore;
	 static String checkingBalanceAfter;
	 static String savingsBalanceAfter;
	 static String checkingBalanceAfterBillPay;
	 double transferAmount = Double.parseDouble(rc.getTransferAmount());
	 static double billAmount = 25.00;
	 static String billPayeeName;
	 static String updatedStreet;
	 static String updatedZip;
	 
	 
	@Test(priority=1,groups={"smoke", "regression", "banking"})
    public void verifyLogin() {
		logger.info("=== E2E Test Started ===");
        LoginPage lp = new LoginPage(driver);
        lp.setUserName(uName);
        logger.info("Entered username");
        lp.setPwd(uPwd);
        logger.info("Entered password");
        lp.clickSubmit();
        
        String title = driver.getTitle();
        Assert.assertEquals(title, "ParaBank | Accounts Overview");
        logger.info("Login successful - E2E Step 1 Passed");
    }
	
	
	@Test(priority=2,dependsOnMethods= {"verifyLogin"}, groups={"regression", "banking"})
	public void verifyOpenNewAccount(){
		logger.info("===opening a new savings acc===");
		OpenNewAccPage op = new OpenNewAccPage(driver);
		
		op.clickOpenAcc();
		logger.info("Account link is clicked");
		
		op.optAccount();
		logger.info("Creating savings acc");
		
		op.chosseAcc();
		logger.info("Checking the sec acc Id");
		
		op.clickAcc();
		logger.info("open account btn is clicked");
		
		String newAccId=op.newAccIdNum();
		Assert.assertNotNull(newAccId);

	    Assert.assertFalse(newAccId.isEmpty(), "Account ID is empty!");
		logger.info("Newly genrated acc id (savings) is:"+newAccId);
		
		logger.info("New Account with the id is generated");
		
	}
	
	 @Test(priority=3, dependsOnMethods={"verifyOpenNewAccount"}, groups={"regression", "banking"})
	    public void verifyAccountOverview() {
	        logger.info("=== Account Overview Step 3 ===");
	        AccountsOverviewPage ao = new AccountsOverviewPage(driver);
	        ao.clickAccOverview();
	        logger.info("Accounts Overview clicked");

	        String savingAcc = ao.getSavingAccNo();
	        String savingBal = ao.getSavingAccBalance();
	        String checkAcc = ao.getCheckAccNo();
	        String checkBal = ao.getCheckAccBalance();
	        
	        checkingBalanceBefore = checkBal;
	        savingsBalanceBefore = savingBal;
	        
	        logger.info("Savings Account No: " + savingAcc);
	        logger.info("Savings Balance: " + savingBal);
	        logger.info("Checking Account No: " + checkAcc);
	        logger.info("Checking Balance: " + checkBal);

	        Assert.assertNotNull(savingAcc, "Savings account not found!");
	        Assert.assertNotNull(checkAcc, "Checking account not found!");
	        
	        logger.info("Account Overview is completed");
	    }
	 
	 @Test(priority=4, dependsOnMethods={"verifyAccountOverview"},groups={"regression", "banking"})
	 public void verifyTransferFunds() {
	     logger.info("=== Transfer Funds Step 4 ===");
	     TransferFundsPage tf = new TransferFundsPage(driver);

	     // Step 1 - Check if balance is sufficient BEFORE transfer
	     double checkBefore = Double.parseDouble(checkingBalanceBefore.replace("$","").replace(",",""));
	     double savBefore = Double.parseDouble(savingsBalanceBefore.replace("$","").replace(",",""));

	     if(checkBefore >= transferAmount) {
	         logger.info("Balance sufficient! Transfer of $100 is valid ✅");
	     } else {
	         Assert.fail("Insufficient balance! Cannot transfer $100");
	     }

	     // Step 2 - Do the transfer
	     tf.clickTransferFunds();
	     logger.info("Transfer Funds link clicked");
	     tf.enterAmount(String.valueOf(transferAmount));
	     logger.info("Amount 100 entered");
	     tf.selectFromAccount();
	     logger.info("From account selected");
	     tf.selectToAccount();
	     logger.info("To account selected");
	     tf.clickTransferBtn();
	     logger.info("Transfer button clicked");

	     String msg = tf.getTransferCompleteMsg();
	     Assert.assertEquals(msg, "Transfer Complete!");
	     logger.info("Transfer Complete message verified ✅");

	     // Step 3 - Go to Account Overview and get balances AFTER transfer
	     AccountsOverviewPage ao = new AccountsOverviewPage(driver);
	     ao.clickAccOverview();
	      checkingBalanceAfter = ao.getCheckAccBalance();
	      savingsBalanceAfter = ao.getSavingAccBalance();

	     double checkAfter = Double.parseDouble(checkingBalanceAfter.replace("$","").replace(",",""));
	     double savAfter = Double.parseDouble(savingsBalanceAfter.replace("$","").replace(",",""));

	     logger.info("Checking Balance AFTER: " + checkingBalanceAfter);
	     logger.info("Savings Balance AFTER: " + savingsBalanceAfter);

	     // Step 4 - Verify balances changed correctly
	     Assert.assertEquals(checkAfter, checkBefore - transferAmount,
	         "Checking balance not decreased correctly!");
	     logger.info("Checking balance decreased by $100 ");

	     Assert.assertEquals(savAfter, savBefore + transferAmount,
	         "Savings balance not increased correctly!");
	     logger.info("Savings balance increased by $100 ");

	     logger.info("Step 4 Passed ");
	 }
	 
	 @Test(priority=5, dependsOnMethods={"verifyTransferFunds"})
	 public void verifyFindTransactions() {
	     logger.info("=== Find Transactions Step 5 ===");
	     FindTransactionPage ft = new FindTransactionPage(driver);

	     ft.clickFindTransactions();
	     logger.info("Find Transactions clicked");

	     // Get today's date in MM-DD-YYYY format
	     String today = new java.text.SimpleDateFormat("MM-dd-yyyy")
	         .format(new java.util.Date());
	     logger.info("Searching for transactions on: " + today);

	     ft.enterTodaysDate();
	     ft.clickFindByDate();
	     logger.info("Find by date clicked");

	     // Verify transaction amount in results
	     String debit = ft.getFirstTransactionDebit();
	     logger.info("Transaction Debit found: " + debit);
	     Assert.assertNotNull(debit, "No transaction found!");

	     // Click on transaction link to see details
	     ft.clickFirstTransaction();
	     logger.info("Transaction link clicked");

	     // Verify transaction details
	     String desc = ft.getTransactionDescription();
	     logger.info("Transaction Description: " + desc);
	     
	     Assert.assertEquals(desc, "Funds Transfer Sent", "Description mismatch!");
	     

	     logger.info("Step 5 completed");
	 }
	 
	 @Test(priority=6, dependsOnMethods={"verifyFindTransactions"}, groups={"regression", "banking"})
	 public void verifyBillPayment() {
	     logger.info("=== Bill Payment Step 6 Started ===");
	     BillPayPage bp = new BillPayPage(driver);
 
	     billPayeeName = "Payee_" + randomString(5);
	     String accNum = randomNum(6);
 
	     bp.clickBillPay();
	     logger.info("Bill Pay link clicked");
 
	     bp.enterPayeeName(billPayeeName);
	     bp.enterPayeeAddress(randomString(8));
	     bp.enterPayeeCity("city_" + randomString(4));
	     bp.enterPayeeState("state_" + randomString(2));
	     bp.enterPayeeZip("560009");
	     bp.enterPayeePhone("98" + randomNum(8));
	     bp.enterPayeeAccountNumber(accNum);
	     bp.enterVerifyAccountNumber(accNum);
	     bp.enterAmount(String.valueOf(billAmount));
	     bp.selectFromAccount();
	     logger.info("Bill pay form filled with payee: " + billPayeeName);
 
	     bp.clickSendPayment();
	     logger.info("Send Payment clicked");
 
	     String msg = bp.getBillPayCompleteMsg();
	     logger.info("Bill pay result text: " + msg);
	     Assert.assertTrue(msg.contains("Bill Payment Complete"), "Bill payment confirmation heading not shown!");
	     logger.info("Bill Payment Complete heading verified");
 
	     // billPayCompleteMsg now returns the whole #billpayResult div text
	     // (heading + confirmation sentence + "See Account Activity..." line)
	     Assert.assertTrue(msg.contains(billPayeeName), "Payee name missing from confirmation text!");
	     Assert.assertTrue(msg.contains("was successful"), "Success wording missing from confirmation text!");
 
	     // Verify checking balance dropped by the bill amount
	     AccountsOverviewPage ao = new AccountsOverviewPage(driver);
	     ao.clickAccOverview();
	     checkingBalanceAfterBillPay = ao.getCheckAccBalance();
 
	     double beforeBill = Double.parseDouble(checkingBalanceAfter.replace("$","").replace(",",""));
	     double afterBill = Double.parseDouble(checkingBalanceAfterBillPay.replace("$","").replace(",",""));
 
	     Assert.assertEquals(afterBill, beforeBill - billAmount, 0.001,
	         "Checking balance not reduced correctly after bill payment!");
	     logger.info("Checking balance correctly reduced by $" + billAmount);
	     logger.info("=== Bill Payment Step 6 Completed Successfully ===");
	 }
	 
	 @Test(priority=7, dependsOnMethods={"verifyBillPayment"})
	 public void verifyRequestLoan() throws Exception {

	     logger.info("=== Request Loan Step 6 Started ===");

	     AccountsOverviewPage ao = new AccountsOverviewPage(driver);
	     RequestLoanPage rl = new RequestLoanPage(driver);

	     logger.info("RequestLoanPage object created");

	     // Navigate to Request Loan
	     logger.info("Attempting to click Request Loan link");

	     Thread.sleep(10000);
	     rl.clickRequestLoan();
	     Thread.sleep(10000);

	     logger.info("Request Loan link clicked successfully");

	     // Balance calculation
	     logger.info("Savings balance after transfer value received: " + savingsBalanceAfter);

	     double savingsBal = Double.parseDouble(
	             savingsBalanceAfter
	             .replace("$", "")
	             .replace(",", "")
	     );

	     logger.info("Converted Savings Balance: " + savingsBal);

	     double loanAmount = savingsBal * 3;
	     double downPayment = savingsBal * 0.10;

	     logger.info("Calculated Loan Amount : " + loanAmount);
	     logger.info("Calculated Down Payment : " + downPayment);

	     // Enter Loan Amount
	     logger.info("Entering Loan Amount");
	     rl.enterLoanAmount(String.valueOf(loanAmount));
	     logger.info("Loan Amount entered successfully");

	     // Enter Down Payment
	     logger.info("Entering Down Payment");
	     rl.enterDownPayment(String.valueOf(downPayment));
	     logger.info("Down Payment entered successfully");

	     // Apply Loan
	     logger.info("Clicking Apply Now button");
	     rl.clickApplyNow();
	     logger.info("Apply Now button clicked successfully");

	     // Success Message Validation
	     logger.info("Fetching success message");

	     String successMsg = rl.getSuccessMessage();

	     logger.info("Success Message Received : " + successMsg);

	     Assert.assertEquals(
	             successMsg,
	             "Congratulations, your loan has been approved."
	     );

	     logger.info("Loan approval message validated");

	     // Loan Account Number Validation
	     logger.info("Fetching new loan account number");

	     String loanAccountNo = rl.getNewAccountNumber();

	     logger.info("Loan Account Number Received : " + loanAccountNo);

	     Assert.assertNotNull(loanAccountNo);
	     Assert.assertFalse(loanAccountNo.isEmpty());

	     logger.info("Loan Account Number generated successfully");

	     // Navigate to Accounts Overview
	     logger.info("Navigating to Accounts Overview");

	     Thread.sleep(10000);

	     ao.clickAccOverview();

	     logger.info("Accounts Overview link clicked");
	     Thread.sleep(10000);

	     WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	     wait.until(ExpectedConditions.titleContains("Accounts Overview"));

	     logger.info("Accounts Overview page loaded");

	     // Verify Loan Account Exists
	     boolean accountPresent = driver.getPageSource().contains(loanAccountNo);
//	     System.out.println(driver.getPageSource());

	     Assert.assertTrue(
	             accountPresent,
	             "Loan account not found in Accounts Overview!"
	     );

	     logger.info("Loan account " + loanAccountNo +
	             " found in Accounts Overview");

	     // Final Summary
	     logger.info("========== LOAN SUMMARY ==========");
	     logger.info("Savings Balance Used : $" + savingsBal);
	     logger.info("Loan Amount Approved : $" + loanAmount);
	     logger.info("Down Payment Used    : $" + downPayment);
	     logger.info("Generated Loan Acc   : " + loanAccountNo);
	     logger.info("==================================");

	     logger.info("=== Request Loan Step 6 Completed Successfully ===");
	 }
	 
	 @Test(priority=8, dependsOnMethods={"verifyRequestLoan"}, groups={"regression", "banking"})
	 public void verifyProfileUpdate() {
	     logger.info("=== Profile Update Step 8 Started ===");
	     UpdateProfilePage up = new UpdateProfilePage(driver);

	     up.clickUpdateContactInfo();
	     logger.info("Update Contact Info link clicked");

	     updatedZip = "56028";
	     up.setZip(updatedZip);
	     logger.info("Entered new zip code: " + updatedZip);

	     up.clickUpdateProfile();
	     logger.info("Update Profile button clicked");

	     String confirmation = up.getConfirmationTitle();
	     logger.info("Confirmation received: " + confirmation);
	     Assert.assertNotNull(confirmation, "No confirmation shown after profile update!");

	     logger.info("=== Profile Update Step 8 Completed Successfully ===");
	 }
	 
	 @Test(priority=9, dependsOnMethods={"verifyProfileUpdate"})
	 public void verifyLogout() throws Exception
	 {
	     logger.info("=== Logout Step 7 Started ===");

	     LogOutClass lp = new LogOutClass(driver);

	     lp.clickLogout();

	     logger.info("Logout link clicked");

	     Thread.sleep(3000);

	     Assert.assertTrue(
	             driver.getCurrentUrl().contains("index.htm"),
	             "Logout failed!"
	     );

	     logger.info("Logout successful");
	     logger.info("=== E2E Flow Completed Successfully ===");
	 }
}
