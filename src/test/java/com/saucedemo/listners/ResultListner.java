package com.saucedemo.listners;

import java.util.Arrays;

import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import com.saucedemo.config.DriverFactory;
import com.saucedemo.tests.BaseTest;
import com.saucedemo.utils.ExtentReporter;

public class ResultListner extends BaseTest implements ITestListener,ISuiteListener{
	
	
	@Override
	public void onStart(ISuite suite) {
		// TODO Auto-generated method stub
		ExtentReporter.intializeReport();
	}
	
	@Override
	public void onTestStart(ITestResult result) {
		String testname=result.getMethod().getMethodName();
		Object[] params=result.getParameters();
		String uniqueId=testname+Arrays.toString(params);
		
		ITestContext context=result.getTestContext();
		if (context.getAttribute(uniqueId) == null) {
			System.out.println("Testcase Level "+ExtentReporter.intializeReport());
			ExtentReporter.createTestcase(ExtentReporter.intializeReport(), result.getMethod().getMethodName());
			context.setAttribute(uniqueId,true);
		}
			
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		ExtentReporter.getTest().log(Status.PASS, MarkupHelper.createLabel(result.getName() + " : PASS", ExtentColor.GREEN));
		
	}

	@Override
	public void onTestFailure(ITestResult result) {
			String snapshot=null;
			snapshot=ExtentReporter.getScreenShot(DriverFactory.getDriver(),result.getName());
			System.out.println(snapshot);
			ExtentReporter.getTest().addScreenCaptureFromPath(snapshot);
			ExtentReporter.getTest().fail("Testcase failed due to error : "+result.getThrowable());
			ExtentReporter.getTest().log(Status.FAIL, MarkupHelper.createLabel(result.getName()+" :FAIL", ExtentColor.RED));

		
		
		
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		 if (result.getMethod().getRetryAnalyzer(result) != null) {
	        // This skip is due to retry, ignore
	        return;
	    }
		ExtentReporter.getTest().log(Status.SKIP, MarkupHelper.createLabel(result.getName()+" : SKIP",ExtentColor.ORANGE));
		
	}

	@Override
	public void onFinish(ISuite suite) {
		System.out.println("End of report");
		ExtentReporter.intializeReport().flush();
	}

}
