package com.eNetBanking.pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LogOutClass {
	WebDriver ldriver;

    public LogOutClass(WebDriver rdriver) {
        ldriver = rdriver;
        PageFactory.initElements(rdriver, this);
    }
    
	@FindBy(xpath="//a[normalize-space()='Log Out']")
	WebElement lnkLogout;

	public void clickLogout()
	{
	    lnkLogout.click();
	}
}
