package com.eNetBanking.pageObjects;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.eNetBanking.testCases.BaseClass;

public class RequestLoanPage {
	WebDriver ldriver;

    public RequestLoanPage(WebDriver rdriver) {
        ldriver = rdriver;
        PageFactory.initElements(rdriver, this);
    }
    
    @FindBy(xpath="//a[normalize-space()='Request Loan']")
    public WebElement requestLoanLink;
    
    @FindBy(xpath="//input[@id='amount']")
    public WebElement txtLoanAmount;
    
    @FindBy(xpath="//input[@id='downPayment']")
    public WebElement txtDownPayment;
    
    @FindBy(xpath="//select[@id='fromAccountId']")
    public WebElement accountDropdown;
    
    @FindBy(xpath="//input[@value='Apply Now']")
    public WebElement btnApplyNow;
    
    @FindBy(xpath="//p[normalize-space()='Congratulations, your loan has been approved.']")
    WebElement successMsg;
    
    @FindBy(xpath="//b[contains(text(),'Your new account number:')]/following-sibling::a")
    WebElement newAccountNumber;
    
    public void clickRequestLoan() {
        WebDriverWait wait = new WebDriverWait(ldriver, Duration.ofSeconds(20));
        wait.until(ExpectedConditions.visibilityOf(requestLoanLink));
//        BaseClass.myClick(requestLoanLink);
        ((JavascriptExecutor)ldriver)
        .executeScript("arguments[0].click();", requestLoanLink);
    }
    
    public void enterLoanAmount(String amount) {
        WebDriverWait wait = new WebDriverWait(ldriver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(txtLoanAmount));
        BaseClass.type(txtLoanAmount, amount);
    }

    public void enterDownPayment(String amount) {
        WebDriverWait wait = new WebDriverWait(ldriver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(txtDownPayment));
        BaseClass.type(txtDownPayment, amount);
    }

    public void clickApplyNow() {
        WebDriverWait wait = new WebDriverWait(ldriver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(btnApplyNow));
        BaseClass.myClick(btnApplyNow);
    }

    public String getSuccessMessage() {
        WebDriverWait wait = new WebDriverWait(ldriver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(successMsg));
        return successMsg.getText();
    }

    public String getNewAccountNumber() {
        WebDriverWait wait = new WebDriverWait(ldriver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(newAccountNumber));
        return newAccountNumber.getText();
    }
}
