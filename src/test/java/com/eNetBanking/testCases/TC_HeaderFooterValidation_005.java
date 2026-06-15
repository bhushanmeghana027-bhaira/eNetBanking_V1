package com.eNetBanking.testCases;

import org.testng.annotations.Test;

import com.eNetBanking.pageObjects.HeaderFooterPage;

import org.testng.Assert;
public class TC_HeaderFooterValidation_005 extends BaseClass {
	
	@Test(priority=1, groups={ "ui", "footer"})
	public void verifyFooterLinks() {
		logger.info("=== Footer Links Validation Started ===");
		HeaderFooterPage fp = new HeaderFooterPage(driver);
		
		logger.info("== checking whether home link is clickable==");
		Assert.assertTrue(fp.isHomeLinkEnabled());
		fp.homeClick();
		
		logger.info("===check the title===");
		String title = driver.getTitle();
		Assert.assertEquals(title,"ParaBank | Welcome | Online Banking");
		
		logger.info("===check the url===");
		Assert.assertTrue(driver.getCurrentUrl().contains("index.htm"));
		
	}
	
	 @Test(priority=2,groups={"regression"})
	    public void verifyAboutUsLink() {
	        logger.info("=== Checking About Us Link ===");
	        driver.navigate().back();
	        HeaderFooterPage fp = new HeaderFooterPage(driver);
	        
	        Assert.assertTrue(fp.isAboutUsLinkEnabled());
	        fp.aboutUsClick();
	        
	        logger.info("===check the title===");
			String title = driver.getTitle();
			Assert.assertEquals(title,"ParaBank | About Us");
			
			logger.info("===check the url===");
			Assert.assertTrue(driver.getCurrentUrl().contains("about.htm"));
			
	        
	        logger.info("About Us link verified");
	    }
	 
	 @Test(priority=3)
	    public void verifyServicesLink() {
	        logger.info("=== Checking Services Link ===");
	        driver.navigate().back();
	        HeaderFooterPage fp = new HeaderFooterPage(driver);
	        
	        Assert.assertTrue(fp.isServicesLinkEnabled());
	        fp.servicesClick();
	        
	        logger.info("===check the title===");
			String title = driver.getTitle();
			Assert.assertEquals(title,"ParaBank | Services");
			
			logger.info("===check the url===");
			Assert.assertTrue(driver.getCurrentUrl().contains("services.htm"));
			
	        logger.info("Services link verified");
	    }
	 
	 @Test(priority=4)
	    public void verifyProductsLink() {
	        logger.info("=== Checking Products Link ===");
	        driver.navigate().back();
	        HeaderFooterPage fp = new HeaderFooterPage(driver);
	        
	        Assert.assertTrue(fp.isProductsLinkEnabled());
	        fp.productsClick();
	        
	        logger.info("===check the title===");
			String title = driver.getTitle();
			Assert.assertEquals(title,"Automated Software Testing Tools - Ensure Quality - Parasoft");
			
			logger.info("===check the url===");
			Assert.assertTrue(driver.getCurrentUrl().contains("products"));
			
	        logger.info("Products link verified");
	    }
	 
	 @Test(priority=5)
	    public void verifyLocationLink() {
	        logger.info("=== Checking Location Link ===");
	        driver.navigate().back();
	        HeaderFooterPage fp = new HeaderFooterPage(driver);
	        Assert.assertTrue(fp.isLocationLinkEnabled());
	        fp.locationClick();
	        
	        logger.info("===check the title===");
			String title = driver.getTitle();
			Assert.assertEquals(title,"Automated Software Testing Solutions For Every Testing Need");
			
			logger.info("===check the url===");
			System.out.println(driver.getCurrentUrl());
			Assert.assertTrue(driver.getCurrentUrl().contains("solutions"));
			
	        logger.info("Location link verified");
	    }
	 
	 @Test(priority=6)
	    public void verifyForumLink() {
	        logger.info("=== Checking Forum Link ===");
	        driver.navigate().back();
	        HeaderFooterPage fp = new HeaderFooterPage(driver);
	        
	        Assert.assertTrue(fp.isForumLinkEnabled());
	        fp.forumClick();
	        
	        logger.info("===check the title===");
			String title = driver.getTitle();
			Assert.assertEquals(title,"Home - Parasoft Forums");
			
			logger.info("===check the url===");
			Assert.assertTrue(driver.getCurrentUrl().contains("forums"));
			
	        logger.info("Forum link verified");
	    }
	 
	 @Test(priority=7)
	    public void verifySiteMapLink() {
	        logger.info("=== Checking Site Map Link ===");
	        driver.navigate().back();
	        HeaderFooterPage fp = new HeaderFooterPage(driver);
	        Assert.assertTrue(fp.isSiteMapLinkEnabled());
	        fp.siteMapClick();
	        
	        logger.info("===check the title===");
			String title = driver.getTitle();
			Assert.assertEquals(title,"ParaBank | Site Map");
			
			logger.info("===check the url===");
			Assert.assertTrue(driver.getCurrentUrl().contains("sitemap"));
			
	        logger.info("Site Map link verified");
	    }
	 @Test(priority=8)
	    public void verifyContactUsLink() {
	        logger.info("=== Checking Contact Us Link ===");
	        HeaderFooterPage fp = new HeaderFooterPage(driver);
	        Assert.assertTrue(fp.isContactUsLinkEnabled());
	        fp.contactUsClick();
	        
	        logger.info("===check the title===");
			String title = driver.getTitle();
			Assert.assertEquals(title,"ParaBank | Customer Care");
			
			logger.info("===check the url===");
			Assert.assertTrue(driver.getCurrentUrl().contains("contact"));
	
	        logger.info("Contact Us link verified");
	    }
	 
	 @Test(priority=9,groups={"regression", "ui", "header"})
	 public void verifyHeaderLogo() {
	     logger.info("=== Checking Header Logo ===");
	     driver.navigate().back();
	     HeaderFooterPage hp = new HeaderFooterPage(driver);
	     Assert.assertTrue(hp.isLogoDisplayed(), "Logo not displayed!");
	     logger.info("Logo verified ");
	 }

	 
	 @Test(priority=10)
	 public void verifyHeaderAboutUsLink() {
	     logger.info("=== Checking Header About Us Link ===");
	     driver.get(baseUrl);
	     HeaderFooterPage hp = new HeaderFooterPage(driver);
	     Assert.assertTrue(hp.isHeaderAboutUsEnabled(), "Header About Us not enabled!");
	     hp.headerAboutUsClick();
	     logger.info("===check the title===");
	     String title = driver.getTitle();
	     Assert.assertEquals(title, "ParaBank | About Us");
	     logger.info("===check the url===");
	     Assert.assertTrue(driver.getCurrentUrl().contains("about.htm"));
	     logger.info("Header About Us verified ");
	 }

	 @Test(priority=11)
	 public void verifyHeaderServicesLink() {
	     logger.info("=== Checking Header Services Link ===");
	     driver.navigate().back();
	     HeaderFooterPage hp = new HeaderFooterPage(driver);
	     Assert.assertTrue(hp.isHeaderServicesEnabled(), "Header Services not enabled!");
	     hp.headerServicesClick();
	     logger.info("===check the title===");
	     String title = driver.getTitle();
	     Assert.assertEquals(title, "ParaBank | Services");
	     logger.info("===check the url===");
	     Assert.assertTrue(driver.getCurrentUrl().contains("services.htm"));
	     logger.info("Header Services verified ");
	 }

	 @Test(priority=12)
	 public void verifyHeaderProductsLink() {
	     logger.info("=== Checking Header Products Link ===");
	     driver.navigate().back();
	     HeaderFooterPage hp = new HeaderFooterPage(driver);
	     Assert.assertTrue(hp.isHeaderProductsEnabled(), "Header Products not enabled!");
	     hp.headerProductsClick();
	     logger.info("===check the title===");
	     String title = driver.getTitle();
	     Assert.assertEquals(title, "Automated Software Testing Tools - Ensure Quality - Parasoft");
	     logger.info("===check the url===");
	     Assert.assertTrue(driver.getCurrentUrl().contains("products"));
	     logger.info("Header Products verified ");
	 }

	 @Test(priority=13)
	 public void verifyHeaderLocationsLink() {
	     logger.info("=== Checking Header Locations Link ===");
	     driver.navigate().back();
	     HeaderFooterPage hp = new HeaderFooterPage(driver);
	     Assert.assertTrue(hp.isHeaderLocationsEnabled(), "Header Locations not enabled!");
	     hp.headerLocationsClick();
	     logger.info("===check the title===");
	     String title = driver.getTitle();
	     Assert.assertEquals(title, "Automated Software Testing Solutions For Every Testing Need");
	     logger.info("===check the url===");
	     Assert.assertTrue(driver.getCurrentUrl().contains("solutions"));
	     logger.info("Header Locations verified ");
	 }

	 @Test(priority=14)
	 public void verifyAdminPageLink() {
	     logger.info("=== Checking Admin Page Link ===");
	     driver.navigate().back();
	     HeaderFooterPage hp = new HeaderFooterPage(driver);
	     Assert.assertTrue(hp.isAdminPageEnabled(), "Admin Page not enabled!");
	     hp.adminPageClick();
	     logger.info("===check the title===");
	     String title = driver.getTitle();
	     Assert.assertEquals(title, "ParaBank | Administration");
	     logger.info("===check the url===");
	     Assert.assertTrue(driver.getCurrentUrl().contains("admin.htm"));
	     logger.info("Admin Page verified ");
	 }

}
