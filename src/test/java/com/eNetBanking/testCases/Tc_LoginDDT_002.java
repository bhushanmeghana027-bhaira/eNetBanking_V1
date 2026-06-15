package com.eNetBanking.testCases;

import java.io.IOException;

import org.apache.log4j.Logger;
import org.openqa.selenium.NoAlertPresentException;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.eNetBanking.pageObjects.LoginPage;
import com.eNetBanking.utilities.XlUtils;

import junit.framework.Assert;

public class Tc_LoginDDT_002 extends BaseClass {
	@Test(dataProvider="LoginData")
	public void loginDDt(String username,String password) {
		LoginPage lp = new LoginPage(driver);
		lp.setUserName(username);
		logger.info("USername is provided");
		lp.setPwd(password);
		logger.info("PAssword is provided");
		lp.clickSubmit();
		
		boolean isError  = lp.isErrorMessageDisplayed();

		if(isError ) {
			Assert.assertTrue(false);
		    logger.warn("Login failed as expected");
		}
		else {
			Assert.assertTrue(true);
			lp.clicklogout();
		    
		    logger.info("Login passed");
		    
		    driver.switchTo().defaultContent();
		}
		
	}
	
	
	
	@DataProvider(name="LoginData")
	String[][] getData() throws IOException{
		String path =System.getProperty("user.dir")+"/src/test/java/com/eNetBanking/testData/LoginDataParaBank.xlsx";
		int rownum=XlUtils.getRowCount(path, "Sheet1");
		int cocount=XlUtils.getCellCount(path, "Sheet1",1);
		
		String logindata[][]= new String[rownum][cocount];
		for(int i=1;i<=rownum;i++) {
			for(int j=0;j<cocount;j++) {
//				System.out.println(logindata[i][j]);
				logindata[i-1][j]=XlUtils.getCellData(path,"Sheet1", i,j);//1 0
				
			}
			
		}
		return logindata;
	}
}
