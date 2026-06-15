package com.eNetBanking.pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.eNetBanking.testCases.BaseClass;


public class AddCustomerPage {
	WebDriver ldriver;
	
	public AddCustomerPage(WebDriver rdriver){
		ldriver=rdriver;
		PageFactory.initElements(rdriver, this);
	}
	
	@FindBy(name="customer.firstName")
	public WebElement fName;
	
	@FindBy(name="customer.lastName")
	public WebElement lName;
	
	@FindBy(name="customer.address.street")
	public WebElement address;
	
	@FindBy(name="customer.address.city")
	public WebElement city;
	
	@FindBy(name="customer.address.state")
	public WebElement state;
	
	@FindBy(name="customer.address.zipCode")
	public WebElement zipcode;
	
	@FindBy(name="customer.phoneNumber")
	public WebElement phone;
	
	@FindBy(name="customer.ssn")
	public WebElement ssn;
	
	@FindBy(name="customer.username")
	public WebElement txtusername;
	
	@FindBy(name="customer.password")
	public WebElement txtpwd;
	
	@FindBy(name="repeatedPassword")
	public WebElement confirmpwd;
	
	@FindBy(xpath="//*[contains(text(),\"Register\")]")
	public WebElement regLink;
	
	@FindBy(xpath="//input[@value=\"Register\"]")
	public WebElement regSubmit;
	
	public void clickregLink() {
		BaseClass.myClick(regLink);
	}
	public void clickregSubmit() {
		BaseClass.myClick(regSubmit);
	}
	
	
	public void fname(String afName) {
		BaseClass.type(fName, afName);
	}

	    public void enterLastName(String alName) {
	        BaseClass.type(lName, alName);
	    }

	    public void enterAddress(String aAddress) {
	        BaseClass.type(address, aAddress);
	    }

	    public void enterCity(String aCity) {
	        BaseClass.type(city, aCity);
	    }

	    public void enterState(String aState) {
	        BaseClass.type(state, aState);
	    }

	    public void enterZipCode(String aZip) {
	        BaseClass.type(zipcode, aZip);
	    }

	    public void enterPhone(String aPhone) {
	        BaseClass.type(phone, aPhone);
	    }

	    public void enterSSN(String aSSN) {
	        BaseClass.type(ssn, aSSN);
	    }

	    public void enterUsername(String aUser) {
	        BaseClass.type(txtusername, aUser);
	    }

	    public void enterPassword(String aPwd) {
	        BaseClass.type(txtpwd, aPwd);
	    }

	    public void enterConfirmPassword(String aCPwd) {
	        BaseClass.type(confirmpwd, aCPwd);
	    }
	
	
	
	
	
}
