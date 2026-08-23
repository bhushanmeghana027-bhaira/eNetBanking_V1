package com.eNetBanking.testCases;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;
import com.eNetBanking.utilities.RetryAnalyzer;

import com.eNetBanking.pageObjects.LoginPage;

public class TC_LoginPage_001 extends BaseClass{
	
	@Test(retryAnalyzer = RetryAnalyzer.class)
	public void loginTest() throws IOException {
		
		logger.info("URL is opened");
		LoginPage lp = new LoginPage(driver);
		lp.setUserName(uName);
		logger.info("enetered username");
		lp.setPwd(uPwd);
		logger.info("enetered pwd");
		lp.clickSubmit();
		
		System.out.println(driver.getTitle());
		if(driver.getTitle().equals("ParaBank | Accounts Overview")) {
			Assert.assertTrue(true);
			logger.info("login test passed");
		}
		else {
			captureScreen(driver,"loginTest");
			Assert.assertTrue(false);
		logger.info("login test failed");
		}
		
	}
}
