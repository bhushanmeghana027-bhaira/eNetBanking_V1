package com.eNetBanking.utilities;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.testng.ITestContext;
import org.testng.ITestResult;
import org.testng.TestListenerAdapter;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import com.aventstack.extentreports.reporter.ExtentSparkReporter; // 1. Updated Import
import com.aventstack.extentreports.reporter.configuration.Theme;

public class Reporting extends TestListenerAdapter
{
    // 2. Changed type to ExtentSparkReporter to prevent Type Mismatch errors
    public ExtentSparkReporter sparkReporter; 
    public ExtentReports extent;
    public ExtentTest logger;
    
    public void onStart(ITestContext testContext)
    {
        String timeStamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());
        String repName="Test-Report-"+timeStamp+".html";
        
        // 3. Initialized using SparkReporter
        sparkReporter = new ExtentSparkReporter(System.getProperty("user.dir")+ "/test-output/"+repName);
        
        // If your XML configuration is breaking, you can comment this out or use a modern JSON/Properties config
        try {
            sparkReporter.loadXMLConfig(System.getProperty("user.dir")+ "/extent-config.xml");
        } catch (IOException e) {
            e.printStackTrace();
        }
        
        extent = new ExtentReports();
        extent.attachReporter(sparkReporter);
        
        extent.setSystemInfo("Host name","localhost");
        extent.setSystemInfo("Environment","QA");
        extent.setSystemInfo("user","pavan"); // Classic Pavan Kumar / SDET course setup!
        
        // 4. Set modern configuration settings (Removed deleted ChartLocation)
        sparkReporter.config().setDocumentTitle("InetBanking Test Project"); 
        sparkReporter.config().setReportName("Functional Test Automation Report"); 
        sparkReporter.config().setTheme(Theme.DARK);
    }
    
    public void onTestSuccess(ITestResult tr)
    {
        logger=extent.createTest(tr.getName()); 
        logger.log(Status.PASS,MarkupHelper.createLabel(tr.getName(),ExtentColor.GREEN)); 
    }
    
    public void onTestFailure(ITestResult tr)
    {
        logger=extent.createTest(tr.getName()); 
        logger.log(Status.FAIL,MarkupHelper.createLabel(tr.getName(),ExtentColor.RED)); 
        
        // Fixed file path escaping to make it cross-platform safe
        String screenshotPath=System.getProperty("user.dir") + File.separator + "Screenshots" + File.separator + tr.getName() + ".png";
        
        File f = new File(screenshotPath); 
        
        if(f.exists())
        {
            try {
                // In v5, addScreenCaptureFromPath is called directly on the test/logger object
                logger.fail("Screenshot is below:").addScreenCaptureFromPath(screenshotPath);
            } 
            catch (Exception e) 
            {
                e.printStackTrace();
            }
        }
    }
    
    public void onTestSkipped(ITestResult tr)
    {
        logger=extent.createTest(tr.getName()); 
        logger.log(Status.SKIP,MarkupHelper.createLabel(tr.getName(),ExtentColor.ORANGE));
    }
    
    public void onFinish(ITestContext testContext)
    {
        extent.flush();
    }
}