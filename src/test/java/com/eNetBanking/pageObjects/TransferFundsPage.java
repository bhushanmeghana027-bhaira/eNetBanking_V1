package com.eNetBanking.pageObjects;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.eNetBanking.testCases.BaseClass;

public class TransferFundsPage {
WebDriver ldriver;
	
	public TransferFundsPage(WebDriver rdriver) {
		ldriver=rdriver;
		PageFactory.initElements(rdriver, this);
	}
	
	@FindBy(xpath="//a[contains(text(),\"Transfer Funds\")]")
	public WebElement transferFundsLink;
	
	@FindBy(xpath="//input[@id=\"amount\"]")
	public WebElement amountField;
	
	@FindBy(xpath="//select[@id=\"fromAccountId\"]")
	public WebElement fromAccountDropdown;
	
	@FindBy(xpath="//select[@id=\"toAccountId\"]")
	public WebElement toAccountDropdown;
	
	@FindBy(xpath="//input[@type=\"submit\"]")
	public WebElement transferBtn;
	
	@FindBy(xpath="(//h1[@class=\"title\"])[2]")
	public WebElement transferCompleteMsg;
	
	
	public void clickTransferFunds() {
        WebDriverWait wait = new WebDriverWait(ldriver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(transferFundsLink));
        BaseClass.myClick(transferFundsLink);
    }

    public void clickTransferBtn() {
        BaseClass.myClick(transferBtn);
    }
    
    public void enterAmount(String amount) {
        WebDriverWait wait = new WebDriverWait(ldriver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(amountField));
        BaseClass.type(amountField, amount);
    }
    
    public void selectFromAccount() {
        WebDriverWait wait = new WebDriverWait(ldriver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(
            By.cssSelector("#fromAccountId option"), 0));
        BaseClass.selectingByIndex(fromAccountDropdown, 0);
    }
    
    public void selectToAccount() {
        WebDriverWait wait = new WebDriverWait(ldriver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(
            By.cssSelector("#toAccountId option"), 0));
        BaseClass.selectingByIndex(toAccountDropdown, 1);
    }
    
    public String getTransferCompleteMsg() {
        WebDriverWait wait = new WebDriverWait(ldriver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(transferCompleteMsg));
        return transferCompleteMsg.getText();
    }

	
	
}
