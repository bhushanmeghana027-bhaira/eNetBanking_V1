package com.eNetBanking.testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.eNetBanking.pageObjects.LoginPage;

public class Tc_SecurityTests_006 extends BaseClass {
	// This class relies on BaseClass @BeforeClass navigating fresh to the login
		// page (baseUrl) with no prior session, so both tests here start logged out.
	 
		@Test(priority = 1, groups = { "regression", "security" })
		public void verifyDirectURLAccessRestricted() {
			logger.info("=== Security Test: Direct URL Access Started ===");
	 
			// Attempt to hit an authenticated page directly without logging in first
			String protectedUrl = "https://parabank.parasoft.com/parabank/overview.htm";
			driver.get(protectedUrl);
			logger.info("Navigated directly to protected URL: " + protectedUrl);
	 
			String currentUrl = driver.getCurrentUrl();
			String pageTitle = driver.getTitle();
			logger.info("Landed on: " + currentUrl + " | Title: " + pageTitle);
	 
			// If a "Log Out" link is present, that means an authenticated session view
			// rendered without ever logging in - which would be the actual security hole
			boolean loggedInIndicatorPresent = isLoggedInIndicatorPresent();
			Assert.assertFalse(loggedInIndicatorPresent,
					"Protected page rendered an authenticated view without login!");
	 
			logger.info("Direct URL access correctly restricted (no authenticated session detected)");
			logger.info("=== Security Test: Direct URL Access Completed ===");
		}
	 
		@Test(priority = 2, groups = { "regression", "security" })
		public void verifySQLInjectionInLogin() {
			logger.info("=== Security Test: SQL Injection in Login Started ===");
	 
			driver.get(baseUrl);
			LoginPage lp = new LoginPage(driver);
	 
			String maliciousUsername = "' OR '1'='1";
			String maliciousPassword = "' OR '1'='1' --";
	 
			lp.setUserName(maliciousUsername);
			lp.setPwd(maliciousPassword);
			logger.info("Entered SQL-injection-style credentials");
	 
			lp.clickSubmit();
			logger.info("Login submitted with malicious input");
	 
			// The app must NOT log in and must NOT throw an unhandled exception/crash -
			// it should show a normal invalid-login error same as any bad credentials
			String title = driver.getTitle();
			Assert.assertNotEquals(title, "ParaBank | Accounts Overview",
					"SQL injection style input allowed login - possible SQL injection vulnerability!");
	 
			boolean errorShown = lp.isErrorMessageDisplayed();
			logger.info("Error message displayed after malicious login attempt: " + errorShown);
			Assert.assertTrue(errorShown, "No error message shown for invalid/malicious login input!");
	 
			logger.info("SQL-injection-style input correctly rejected, no unauthorized access");
			logger.info("=== Security Test: SQL Injection in Login Completed ===");
		}
	 
		private boolean isLoggedInIndicatorPresent() {
			try {
				return driver.findElement(org.openqa.selenium.By.xpath("//a[contains(text(),\"Log Out\")]"))
						.isDisplayed();
			} catch (Exception e) {
				return false;
			}
		}
	
}
