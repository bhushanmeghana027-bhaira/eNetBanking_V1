package com.eNetBanking.pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.eNetBanking.testCases.BaseClass;

public class HeaderFooterPage {
	WebDriver ldriver;
	
	public HeaderFooterPage(WebDriver rdriver) {
		ldriver=rdriver;
		PageFactory.initElements(rdriver, this);
	}
	
	@FindBy(xpath="//a[contains(text(),\"Home\")]")
	public WebElement homeLink;
	
	@FindBy(xpath="//div[@id='footerPanel']//a[contains(text(),\"About Us\")]")
	public WebElement aboutUsLink;
	
	@FindBy(xpath="//div[@id='footerPanel']//a[contains(text(),\"Services\")]")
	public WebElement servicsesLink;
	
	@FindBy(xpath="//div[@id='footerPanel']//a[contains(text(),\"Products\")]")
	public WebElement productsLink;
	
	@FindBy(xpath="//div[@id='footerPanel']//a[contains(text(),\"Location\")]")
	public WebElement locationLink;
	
	@FindBy(xpath="//a[normalize-space()=\"Forum\"]")
	public WebElement forumLink;
	
	@FindBy(xpath="//a[normalize-space()=\"Site Map\"]")
	public WebElement siteMapLink;
	
	@FindBy(xpath ="//a[normalize-space()=\"Contact Us\"]")
	public WebElement contactUsLink;
	
	
//	====header validation elements
	@FindBy(xpath="//li[@class='Solutions']")
	public WebElement solutionsLink;
	
	@FindBy(xpath="//ul[@class='leftmenu']//li//a[@href='about.htm'][normalize-space()='About Us']")
	public WebElement headerAboutUsLink;

	@FindBy(xpath="//ul[@class='leftmenu']//li//a[@href='services.htm'][normalize-space()='Services']")
	public WebElement headerServicesLink;
	
	@FindBy(xpath="//ul[@class='leftmenu']//a[normalize-space()='Products']")
	public WebElement headerProductsLink;

	@FindBy(xpath="//ul[@class='leftmenu']//a[normalize-space()='Locations']")
	public WebElement headerLocationsLink;

	@FindBy(xpath="//a[normalize-space()='Admin Page']")
	public WebElement adminPageLink;
	
	@FindBy(xpath="//img[@title='ParaBank']")
	public WebElement logo;
	
	public void homeClick() {
		BaseClass.myClick(homeLink);
	}
	
	public void servicesClick() {
        BaseClass.myClick(servicsesLink);
    }
	
	 public void aboutUsClick() {
	        BaseClass.myClick(aboutUsLink);
	  }


    public void productsClick() {
        BaseClass.myClick(productsLink);
    }

    public void locationClick() {
        BaseClass.myClick(locationLink);
    }

    public void forumClick() {
        BaseClass.myClick(forumLink);
    }

    public void siteMapClick() {
        BaseClass.myClick(siteMapLink);
    }

    public void contactUsClick() {
        BaseClass.myClick(contactUsLink);
    }
    
    
	public boolean isHomeLinkEnabled() {
	    return homeLink.isEnabled();
	}
	
	public boolean isAboutUsLinkEnabled() {
        return aboutUsLink.isEnabled();
    }

    public boolean isServicesLinkEnabled() {
        return servicsesLink.isEnabled();
    }

    public boolean isProductsLinkEnabled() {
        return productsLink.isEnabled();
    }

    public boolean isLocationLinkEnabled() {
        return locationLink.isEnabled();
    }

    public boolean isForumLinkEnabled() {
        return forumLink.isEnabled();
    }

    public boolean isSiteMapLinkEnabled() {
        return siteMapLink.isEnabled();
    }

    public boolean isContactUsLinkEnabled() {
        return contactUsLink.isEnabled();
    }
    
    public void solutionsClick() {
        BaseClass.myClick(solutionsLink);
    }

    public void headerAboutUsClick() {
        BaseClass.myClick(headerAboutUsLink);
    }

    public void headerServicesClick() {
        BaseClass.myClick(headerServicesLink);
    }

    public void headerProductsClick() {
        BaseClass.myClick(headerProductsLink);
    }

    public void headerLocationsClick() {
        BaseClass.myClick(headerLocationsLink);
    }

    public void adminPageClick() {
        BaseClass.myClick(adminPageLink);
    }
    
    public boolean isSolutionsEnabled() {
        return solutionsLink.isEnabled();
    }

    public boolean isHeaderAboutUsEnabled() {
        return headerAboutUsLink.isEnabled();
    }

    public boolean isHeaderServicesEnabled() {
        return headerServicesLink.isEnabled();
    }

    public boolean isHeaderProductsEnabled() {
        return headerProductsLink.isEnabled();
    }

    public boolean isHeaderLocationsEnabled() {
        return headerLocationsLink.isEnabled();
    }

    public boolean isAdminPageEnabled() {
        return adminPageLink.isEnabled();
    }

    // ===== Logo =====
    public boolean isLogoDisplayed() {
        return logo.isDisplayed();
    }
	
	
	
}
