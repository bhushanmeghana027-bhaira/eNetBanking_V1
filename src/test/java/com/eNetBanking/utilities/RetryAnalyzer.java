package com.eNetBanking.utilities;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryAnalyzer implements IRetryAnalyzer{
	 int retryCount = 0;
	    int maxRetry = 3;   //let every tc retry 2 times
	    @Override
	    public boolean retry(ITestResult result) {

	        if (retryCount < maxRetry) {
	            retryCount++;
	            return true;   // re-run test
	        }
	        return false;      // stop retrying
	    }
}
