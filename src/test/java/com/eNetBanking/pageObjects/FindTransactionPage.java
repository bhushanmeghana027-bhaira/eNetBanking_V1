package com.eNetBanking.pageObjects;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.eNetBanking.testCases.BaseClass;

public class FindTransactionPage {
	WebDriver ldriver;

    public FindTransactionPage(WebDriver rdriver) {
        ldriver = rdriver;
        PageFactory.initElements(rdriver, this);
    }
    
    @FindBy(xpath="//a[contains(text(),\"Find Transaction\")]")
    WebElement findTransactionLink;
    
    @FindBy(id="accountId")
    WebElement accountDropdown;
    
    @FindBy(id="transactionDate")
    WebElement dateField;
    
    @FindBy(xpath="//button[@type='submit' and @id='findByDate']")
    WebElement findTransactionBtn;
    
    @FindBy(xpath="//table[@id='transactionTable']/descendant::tbody[@id='transactionBody']/child::tr[1]/child::td[2]/child::a")
    public WebElement firstTransactionLink;
    
    @FindBy(xpath="//table[@id='transactionTable']/descendant::tbody[@id='transactionBody']/child::tr[1]/child::td[3]")
    public WebElement firstTransactionDebit;
    
    @FindBy(xpath="//b[normalize-space()='Transaction ID:']")
    public WebElement transactionId;
    
    @FindBy(xpath="//td[normalize-space()='Funds Transfer Sent']")
    public WebElement transactionDescription;

    @FindBy(xpath="//td[@align='right' and contains(., 'Amount')]")
    public WebElement transactionAmount;
    
    public void clickFindTransactions() {
        WebDriverWait wait = new WebDriverWait(ldriver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(findTransactionLink));
        BaseClass.myClick(findTransactionLink);
    }
    
    public void clickFindByDate() {
        BaseClass.myClick(findTransactionBtn);
    }
    public void enterTodaysDate() {
        WebDriverWait wait = new WebDriverWait(ldriver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(dateField));
        BaseClass.type(dateField, BaseClass.getTodaysDate());
        System.out.println("Searching transactions for date: " + BaseClass.getTodaysDate());
    }
    
    public void clickFirstTransaction() {
        WebDriverWait wait = new WebDriverWait(ldriver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(firstTransactionLink));
        BaseClass.myClick(firstTransactionLink);
    }
    
    public String getFirstTransactionDebit() {
        WebDriverWait wait = new WebDriverWait(ldriver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(firstTransactionDebit));
        return firstTransactionDebit.getText();
    }
    
    public String getTransactionDescription() {
        WebDriverWait wait = new WebDriverWait(ldriver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(transactionDescription));
        return transactionDescription.getText();
    }

    public String getTransactionAmount() {
        WebDriverWait wait = new WebDriverWait(ldriver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(transactionAmount));
        return transactionAmount.getText();
    }

}
