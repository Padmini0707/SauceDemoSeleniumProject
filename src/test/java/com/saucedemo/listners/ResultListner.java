package com.saucedemo.listners;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import com.saucedemo.tests.BaseTest;
import com.saucedemo.utils.ExtentReporter;

public class ResultListner extends BaseTest implements ITestListener{
	@Override
	public void onStart(ITestContext context) {
		// TODO Auto-generated method stub
		reports=ExtentReporter.intializeReport();
		setUpReport(reports);
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		getTest().log(Status.PASS, MarkupHelper.createLabel(result.getName() + " : PASS", ExtentColor.GREEN));
		
	}

	@Override
	public void onTestFailure(ITestResult result) {
		test=getReport().createTest(result.getName() + "Testcase Failed");
		setUpTest(test);
		String snapshot=null;
		snapshot=ExtentReporter.getScreenShot(getDriver(),result.getName());
		getTest().addScreenCaptureFromPath(snapshot);
		getTest().fail("Testcase failed due to error : "+result.getThrowable());
		getTest().log(Status.FAIL, MarkupHelper.createLabel(result.getName()+" :FAIL", ExtentColor.RED));
		
		
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		getTest().log(Status.SKIP, MarkupHelper.createLabel(result.getName()+" : SKIP",ExtentColor.ORANGE));
		
	}

	@Override
	public void onFinish(ITestContext context) {
		getTest().assignAuthor(System.getProperty("user.name"));
		getTest().assignDevice(System.getProperty("os.name"));
		getReport().flush();
	}

}
