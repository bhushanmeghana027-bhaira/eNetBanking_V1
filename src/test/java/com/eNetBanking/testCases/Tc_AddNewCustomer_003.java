package com.eNetBanking.testCases;

import java.io.IOException;


import org.testng.annotations.Test;

import com.eNetBanking.pageObjects.AddCustomerPage;

import junit.framework.Assert;

public class Tc_AddNewCustomer_003 extends BaseClass {
	@Test
	public void addNewCustomer() throws IOException {
		
		String uUsername= "user"+randomString(3);
		String phone = "98" + randomNum(8);
		String name = "Bh"+randomString(5);
		String add = randomString(8);
		String ci = "city_"+randomString(4);
		String sa = "state_"+randomString(4);
		String ssn = "2"+randomNum(8);
		
		AddCustomerPage acp= new AddCustomerPage(driver);
		acp.clickregLink();
		acp.fname(name);
		acp.enterLastName(name);
		acp.enterAddress(add);
		acp.enterCity(ci);
		acp.enterState(sa);
		acp.enterZipCode("560009");
		acp.enterPhone(phone);
		acp.enterSSN(ssn);
		acp.enterUsername(uUsername);
		acp.enterPassword("Demo#1223");
		acp.enterConfirmPassword("Demo#1223");
		acp.clickregSubmit();
		
		System.out.println("username is:"+uUsername);
		
		boolean res=driver.getPageSource().contains("Welcome");
		if(res==true) {
			logger.info("Susccesfully user was registrd");
			Assert.assertTrue(true);
		}
		else {
			captureScreen(driver,"addNewCustomer");
			Assert.assertTrue(false);
			logger.warn("user registeration failed");
		}
		
	}
	
	
}
