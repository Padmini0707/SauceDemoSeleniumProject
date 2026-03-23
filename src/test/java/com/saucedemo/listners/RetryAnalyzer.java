package com.saucedemo.listners;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

import com.saucedemo.utils.ExtentReporter;

public class RetryAnalyzer  implements IRetryAnalyzer{

	private final int maxRetryCount=1;
	private int retrycount=0;
	@Override
	public boolean retry(ITestResult result) {
		//result.setAttribute("retryCount", retrycount);
		if(retrycount< maxRetryCount) {
			retrycount++;
			//result.setAttribute("retryCount", retrycount);
			//System.out.println("Retry Analyzer Count "+retrycount);
			result.setAttribute("isRetry", true);
			ExtentReporter.getTest().info("Retry Attempt: "+retrycount);
			return true;
		}
		
		// TODO Auto-generated method stub
		return false;
	}

}
