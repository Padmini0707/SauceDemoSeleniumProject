package com.saucedemo.listners;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryAnalyzer  implements IRetryAnalyzer{

	private int maxRetryCount=1;
	private int retrycount=0;
	@Override
	public boolean retry(ITestResult result) {
		if(retrycount<=maxRetryCount) {
			result.setAttribute("retryCount", retrycount);
			retrycount++;
			return true;
		}
		
		// TODO Auto-generated method stub
		return false;
	}

}
