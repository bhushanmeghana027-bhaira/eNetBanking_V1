package com.eNetBanking.pageObjects;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.eNetBanking.testCases.BaseClass;

public class OpenNewAccPage {
	WebDriver ldriver;
	
	public OpenNewAccPage(WebDriver rdriver) {
		ldriver=rdriver;
		PageFactory.initElements(rdriver, this);
	}
	
	@FindBy(xpath="//a[contains(text(),\"Open New\")]")
	public WebElement openAccLink;
	
	@FindBy(xpath="//select[@id=\"type\"]")
	public WebElement opt;
	
	@FindBy(xpath="//select[@id=\"fromAccountId\"]")
	public WebElement accId;
	
	@FindBy(xpath="//input[@value=\"Open New Account\"]")
	public WebElement openAccBtn;
	
	@FindBy(xpath="//a[@id=\"newAccountId\"]")
	public WebElement newAccId;
	
	public void clickOpenAcc() {
		WebDriverWait wait = new WebDriverWait(ldriver, Duration.ofSeconds(10));
	    wait.until(ExpectedConditions.visibilityOf(openAccLink));
		BaseClass.myClick(openAccLink);
	}
	public void optAccount() {
	    WebDriverWait wait = new WebDriverWait(ldriver, Duration.ofSeconds(10));
	    wait.until(ExpectedConditions.visibilityOf(opt));
	    BaseClass.selectingByVisibleText(opt, "SAVINGS");
		
	}
	
	public void chosseAcc(){
		
	    WebDriverWait wait = new WebDriverWait(ldriver, Duration.ofSeconds(15));
	    wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(
	        By.cssSelector("#fromAccountId option"), 0));
	    BaseClass.selectingByIndex(accId, 0);
	}
	
	public void clickAcc() {
		 WebDriverWait wait = new WebDriverWait(ldriver, Duration.ofSeconds(10));
		    wait.until(ExpectedConditions.elementToBeClickable(openAccBtn));
		    JavascriptExecutor js = (JavascriptExecutor) ldriver;
		    js.executeScript("arguments[0].click();", openAccBtn);
		
	}
	
	public String newAccIdNum() {
	    WebDriverWait wait = new WebDriverWait(ldriver, Duration.ofSeconds(10));
	    wait.until(ExpectedConditions.visibilityOf(newAccId));
	    String accNumber = newAccId.getText();  // ← store once
	    System.out.println("New Account Created with ID: " + accNumber);
	    return accNumber;  // ← return the same variable ✅
	}
	
}
