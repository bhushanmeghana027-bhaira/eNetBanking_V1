package com.eNetBanking.pageObjects;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.eNetBanking.testCases.BaseClass;

public class UpdateProfilePage {
	WebDriver ldriver;
	 
	public UpdateProfilePage(WebDriver rdriver) {
		ldriver = rdriver;
		PageFactory.initElements(rdriver, this);
	}
 
	@FindBy(xpath = "//a[normalize-space()='Update Contact Info']")
	public WebElement updateContactInfoLink;
 
	@FindBy(xpath = "//input[@name=\"customer.firstName\"]")
	public WebElement firstNameField;
 
	@FindBy(xpath = "//input[@name=\"customer.lasstName\"]")
	public WebElement lastNameField;
 
	@FindBy(xpath = "//input[@name=\"customer.address.street\"]")
	public WebElement streetField;
 
	@FindBy(xpath = "//input[@name=\"customer.address.city\"]")
	public WebElement cityField;
 
	@FindBy(xpath = "//input[@name=\"customer.address.state\"]")
	public WebElement stateField;
 
	@FindBy(xpath = "//input[@name=\"customer.address.zipCode\"]")
	public WebElement zipField;
 
	@FindBy(id = "customer.phoneNumber")
	public WebElement phoneField;
 
	@FindBy(xpath = "//input[@value=\"Update Profile\"]")
	public WebElement updateProfileBtn;
 
	// NOTE: verify this exact text against the live app - could not browse it from this sandbox
	@FindBy(xpath = "//h1[@class=\"title\"]")
	public WebElement confirmationTitle;
 
	public void clickUpdateContactInfo() {
		WebDriverWait wait = new WebDriverWait(ldriver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(updateContactInfoLink));
		BaseClass.myClick(updateContactInfoLink);
	}
 
	public String getStreet() {
		WebDriverWait wait = new WebDriverWait(ldriver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(streetField));
		return streetField.getAttribute("value");
	}
 
	public void setStreet(String value) {
		BaseClass.type(streetField, value);
	}
 
	public String getZip() {
		WebDriverWait wait = new WebDriverWait(ldriver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(zipField));
		return zipField.getAttribute("value");
	}
 
	public void setZip(String value) {
		WebDriverWait wait = new WebDriverWait(ldriver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(zipField));
		zipField.clear();
		BaseClass.type(zipField, value);
	}
 
	public void setPhone(String value) {
		BaseClass.type(phoneField, value);
	}
 
	public void clickUpdateProfile() {
		BaseClass.myClick(updateProfileBtn);
	}
 
	public String getConfirmationTitle() {
		WebDriverWait wait = new WebDriverWait(ldriver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(confirmationTitle));
		return confirmationTitle.getText();
	}
}
