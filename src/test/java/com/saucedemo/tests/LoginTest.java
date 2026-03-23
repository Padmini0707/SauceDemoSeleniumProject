package com.saucedemo.tests;


import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.saucedemo.config.DriverFactory;
import com.saucedemo.pages.CommonPage;
import com.saucedemo.utils.ExcelReader;
import com.saucedemo.utils.ExtentReporter;

public class LoginTest extends BaseTest{
	@DataProvider(name="LoginTestData")
	public Object[][] readLoginData() {
		try {
			return ExcelReader.fetchTestData("LoginData");
		} catch (Exception e) {
			throw new RuntimeException("Not able to read Excel data ",e);
		}
	}
	
	@Test(dataProvider="LoginTestData")
	public void logintoApplication(String username,String password) {		
		ExtentReporter.getTest().info("Login Test Case with inputs : "+username +"and "+password);
		CommonPage.refreshPage(DriverFactory.getDriver());
		System.out.println("LoginPage Test");
		loginpage.login(username, password);
		logger.info("User is tring to logging in");
		if(username !=null && password!=null) {
			//wait for minute
			try {
				searchpage.checkforLogin();
				logger.info("Login success for the user "+username +"and "+password);
				Assert.assertEquals(CommonPage.getPageTitle(DriverFactory.getDriver()), "Swag Labs","Login Failed");
				ExtentReporter.getTest().pass("Login successful");
				searchpage.Logout();
				logger.info("Login Test Case Passed");
			}
			catch(Exception e) {
				
				logger.info("Check for Login with username and password: "+username +"and "+password);
				Assert.assertTrue(loginpage.checkLoginErrorMessage(), "User able to login with wrong creditionals");
				ExtentReporter.getTest().pass("Aunotherized User Login Failed");
				logger.info("Login Test Case Passed");
				
			}
			
		}
		else if(username==null) {
			logger.info("Check for Login with username and password: "+username +"and "+password);
			Assert.assertTrue(loginpage.checkLoginErrorMessage(), "User able to login with username being null");
			ExtentReporter.getTest().pass("Aunotherized User Login Failed");
			logger.info("Login Test Case Passed");
			//CommonPage.refreshPage(driver);
		}
		else if(password==null){
			logger.info("Check for Login with username and password: "+username +"and "+password);
			Assert.assertTrue(loginpage.checkLoginErrorMessage(), "User able to login with password being null");
			ExtentReporter.getTest().pass("Aunotherized User Login Failed");
			logger.info("Login Test Case Passed");
			//CommonPage.refreshPage(driver);
		}
		else {
			logger.info("Check for Login with username and password: "+username +"and "+password);
			Assert.assertTrue(loginpage.checkLoginErrorMessage(), "User able to login with username & password being null");
			ExtentReporter.getTest().pass("Aunotherized User Login Failed");
			logger.info("Login Test Case Passed");
			//CommonPage.refreshPage(driver);
		}
			
		
	}
	

}
