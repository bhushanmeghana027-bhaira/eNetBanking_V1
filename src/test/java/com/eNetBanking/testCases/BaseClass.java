package com.eNetBanking.testCases;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.apache.commons.lang3.RandomStringUtils;
import org.apache.log4j.Logger;
import org.apache.log4j.PropertyConfigurator;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.openqa.selenium.support.ui.WebDriverWait;


import com.eNetBanking.utilities.ReadConfig;


public class BaseClass  {
	static ReadConfig rc = new ReadConfig();
	public String baseUrl=rc.getApplicationURL();
	public String uName=rc.getUsername();
	public String uPwd=rc.getUserpwd();
	public static WebDriver driver;
	public static Logger logger;
	public static WebDriverWait wait;
	
	@Parameters("browser")
	@BeforeClass(alwaysRun = true)	
	public void setUp(String br) {
		logger = Logger.getLogger("eNetBanking_v1");
		PropertyConfigurator.configure("log4j.properties");
		
		
		if(br.equals("chrome")) {
		System.setProperty("webdriver.chrome.driver", rc.getChromePath());
		driver =new ChromeDriver();
		}
		
		else if (br.equalsIgnoreCase("gecko")) {
//			System.setProperty("webdriver.gecko.driver", rc.getGeckoPath());
			 System.setProperty("webdriver.gecko.driver",
		                System.getProperty("user.dir") + "/Drivers/geckodriver.exe");

			driver =new FirefoxDriver();
			}
		
		else {
	        throw new RuntimeException("Invalid browser: " + br);
	    }
		
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		driver.get(baseUrl);
	}
	
	@AfterClass(alwaysRun = true)
	public void tearDown() {
		if (driver != null) {
		driver.quit();
		}
	}
	
	public void captureScreen(WebDriver driver, String tname) throws IOException {
		TakesScreenshot ts = (TakesScreenshot) driver;
		File source = ts.getScreenshotAs(OutputType.FILE);
		File target = new File(System.getProperty("user.dir") + "/Screenshots/" + tname + ".png");
		FileUtils.copyFile(source, target);
		System.out.println("Screenshot taken");
	}
	
	//entering text method
	public static void type(WebElement element, String value){
        element.clear();
        element.sendKeys(value);
    }
	
	//clicking method
	public static void myClick(WebElement element){
        element.click();
    }
	
	//random string genratior
	public String randomString(int length) {
		String genrated_String = RandomStringUtils.randomAlphabetic(length);
		return genrated_String;
	}
	
	//random number genrator
	 public String randomNum(int l) {
	        return RandomStringUtils.randomNumeric(l);
	    }
	 
	 //dropdown method
	 public static void selectingByVisibleText(WebElement element, String value) {
		 Select sc = new Select(element);
		 sc.selectByVisibleText(value);
	 }
	 
	 public static void selectingByIndex(WebElement element,int nu) {
		 Select sc = new Select(element);
		 sc.selectByIndex(nu);
	 }
	 
	 //todays date method
	 public static String getTodaysDate() {
		    return new java.text.SimpleDateFormat("MM-dd-yyyy")
		        .format(new java.util.Date());
		}
	
}
