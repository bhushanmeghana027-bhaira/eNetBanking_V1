package com.eNetBanking.pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	WebDriver ldriver;
	
	public LoginPage(WebDriver rdriver){
		ldriver=rdriver;
		PageFactory.initElements(rdriver, this);
	}
	
	@FindBy(name="username")
	WebElement username;
	
	@FindBy(name="password")
	WebElement pwd;
	
	@FindBy(xpath="//input[@type=\"submit\"]")
	WebElement lgnbtn;
	
	@FindBy(xpath="//a[contains(text(),\"Log Out\")]")
	WebElement logBtn;
	
	@FindBy(xpath = "//p[@class='error']")
	WebElement errorMsg;
	
	public void setUserName(String uName) {
		username.sendKeys(uName);
	}
	
	public void setPwd(String uPwd) {
		pwd.sendKeys(uPwd);
	}
	
	public void clickSubmit() {
		lgnbtn.click();
	}
	
	public void clicklogout() {
		logBtn.click();
	}
	
	public boolean isErrorMessageDisplayed() {
		try {
	        return errorMsg.isDisplayed();
	    } catch (Exception e) {
	        return false;
	    }
	}
}
