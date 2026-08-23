package com.eNetBanking.pageObjects;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.eNetBanking.testCases.BaseClass;

public class BillPayPage {
	WebDriver ldriver;
	 
	public BillPayPage(WebDriver rdriver) {
		ldriver = rdriver;
		PageFactory.initElements(rdriver, this);
	}
 
	@FindBy(xpath = "//a[contains(text(),\"Bill Pay\")]")
	public WebElement billPayLink;
 
	@FindBy(xpath = "//input[@name=\"payee.name\"]")
	public WebElement payeeName;
 
	@FindBy(xpath =  "//input[@name=\"payee.address.street\"]")
	public WebElement payeeAddress;
 
	@FindBy(xpath = "//input[@name=\"payee.address.city\"]")
	public WebElement payeeCity;
 
	@FindBy(xpath = "//input[@name=\"payee.address.state\"]")
	public WebElement payeeState;
 
	@FindBy(xpath = "//input[@name=\"payee.address.zipCode\"]")
	public WebElement payeeZip;
 
	@FindBy(xpath = "//input[@name=\"payee.phoneNumber\"]")
	public WebElement payeePhone;
 
	@FindBy(xpath = "//input[@name=\"payee.accountNumber\"]")
	public WebElement payeeAccountNumber;
 
	@FindBy(xpath = "//input[@name=\"verifyAccount\"]")
	public WebElement verifyAccountNumber;
 
	@FindBy(xpath = "//input[@name=\"amount\"]")
	public WebElement amountField;
 
	@FindBy(name = "fromAccountId")
	public WebElement fromAccountDropdown;
 
	@FindBy(xpath = "//input[@value=\"Send Payment\"]")
	public WebElement sendPaymentBtn;
 
	@FindBy(xpath = "//div[@id=\"billpayResult\"]")
	public WebElement billPayCompleteMsg;
 
//	@FindBy(xpath = "//div[@id=\"billpayResult\"]//td[@id=\"payeeName\"]")
//	public WebElement resultPayeeName;
// 
//	@FindBy(xpath = "//div[@id=\"billpayResult\"]//td[@id=\"amount\"]")
//	public WebElement resultAmount;
// 
//	@FindBy(xpath = "//div[@id=\"billpayResult\"]//td[@id=\"fromAccountId\"]")
//	public WebElement resultFromAccount;
 
	public void clickBillPay() {
		WebDriverWait wait = new WebDriverWait(ldriver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(billPayLink));
		BaseClass.myClick(billPayLink);
	}
 
	public void enterPayeeName(String value) {
		BaseClass.type(payeeName, value);
	}
 
	public void enterPayeeAddress(String value) {
		BaseClass.type(payeeAddress, value);
	}
 
	public void enterPayeeCity(String value) {
		BaseClass.type(payeeCity, value);
	}
 
	public void enterPayeeState(String value) {
		BaseClass.type(payeeState, value);
	}
 
	public void enterPayeeZip(String value) {
		BaseClass.type(payeeZip, value);
	}
 
	public void enterPayeePhone(String value) {
		BaseClass.type(payeePhone, value);
	}
 
	public void enterPayeeAccountNumber(String value) {
		BaseClass.type(payeeAccountNumber, value);
	}
 
	public void enterVerifyAccountNumber(String value) {
		BaseClass.type(verifyAccountNumber, value);
	}
 
	public void enterAmount(String value) {
		BaseClass.type(amountField, value);
	}
 
	public void selectFromAccount() {
		WebDriverWait wait = new WebDriverWait(ldriver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(fromAccountDropdown));
		BaseClass.selectingByIndex(fromAccountDropdown, 0);
	}
 
	public void clickSendPayment() {
		BaseClass.myClick(sendPaymentBtn);
	}
 
	public String getBillPayCompleteMsg() {
		WebDriverWait wait = new WebDriverWait(ldriver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(billPayCompleteMsg));
		return billPayCompleteMsg.getText();
	}
 
//	public String getResultPayeeName() {
//		return resultPayeeName.getText();
//	}
// 
//	public String getResultAmount() {
//		return resultAmount.getText();
//	}
}
