package com.eNetBanking.pageObjects;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.eNetBanking.testCases.BaseClass;

public class AccountsOverviewPage {
WebDriver ldriver;
	
	public AccountsOverviewPage(WebDriver rdriver) {
		ldriver=rdriver;
		PageFactory.initElements(rdriver, this);
	}
	
	@FindBy(xpath="//a[contains(text(),\"Accounts Overview\")]")
	public WebElement accOverviewLink;
	
	@FindBy(xpath="//tbody/tr[2]/td[1]")
	public WebElement savingAccNo;
	
	@FindBy(xpath="//tbody/tr[2]/td[3]")
	public WebElement savingAccBalance;
	
	@FindBy(xpath="//tbody/tr[1]/td[1]")
	public WebElement checkAccNo;
	
	@FindBy(xpath="//tbody/tr[1]/td[3]")
	public WebElement checkAccBalance;
	
	 public void clickAccOverview() {
	        WebDriverWait wait = new WebDriverWait(ldriver, Duration.ofSeconds(10));
	        wait.until(ExpectedConditions.visibilityOf(accOverviewLink));
	        BaseClass.myClick(accOverviewLink);
	 }
	 
	 public String getSavingAccNo() {
	        WebDriverWait wait = new WebDriverWait(ldriver, Duration.ofSeconds(10));
	        wait.until(ExpectedConditions.visibilityOf(savingAccNo));
	        return savingAccNo.getText();
	    }

	    public String getSavingAccBalance() {
	        WebDriverWait wait = new WebDriverWait(ldriver, Duration.ofSeconds(10));
	        wait.until(ExpectedConditions.visibilityOf(savingAccBalance));
	        return savingAccBalance.getText();
	    }

	    public String getCheckAccNo() {
	        WebDriverWait wait = new WebDriverWait(ldriver, Duration.ofSeconds(10));
	        wait.until(ExpectedConditions.visibilityOf(checkAccNo));
	        return checkAccNo.getText();
	    }

	    public String getCheckAccBalance() {
	        WebDriverWait wait = new WebDriverWait(ldriver, Duration.ofSeconds(10));
	        wait.until(ExpectedConditions.visibilityOf(checkAccBalance));
	        return checkAccBalance.getText();
	    }
	
}
