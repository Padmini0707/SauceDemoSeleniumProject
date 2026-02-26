package com.saucedemo.tests;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.saucedemo.config.DriverFactory;
import com.saucedemo.pages.CartPage;
import com.saucedemo.pages.LoginPage;
import com.saucedemo.pages.SearchPage;
import com.saucedemo.utils.ConfigReader;
import com.saucedemo.utils.ExtentReporter;

public class BaseTest {
	
	ThreadLocal<WebDriver> tdriver=new ThreadLocal<>();
	WebDriver driver=null;
	ExtentReports reports=null;
	ExtentTest test=null;
	LoginPage loginpage=null;
	SearchPage searchpage=null;
	CartPage cartpage=null;
	
	
	public void setUpDriver(WebDriver driver) {
		tdriver.set(driver);
	}
	
	public WebDriver getDriver() {
		return tdriver.get();
	}
	//@BeforeSuite
	public void setUpPrerequest() {
		reports=ExtentReporter.intializeReport();
	}
	
	
	@BeforeClass
	public void setupBrowser() {
		
		driver=DriverFactory.intializeDriver("chrome");
		setUpDriver(driver);
		getDriver().manage().window().maximize();
		getDriver().manage().deleteAllCookies();
		getDriver().get(ConfigReader.getUrl());
		
		//assign the respective objects
		loginpage=new LoginPage(getDriver());
		searchpage=new SearchPage(getDriver());
		cartpage=new CartPage(getDriver());
	}
	
	@AfterClass
	public void tearDown() {
		tdriver.remove();
		loginpage=null;
		searchpage=null;
		cartpage=null;
	}
	
	
	//@AfterSuite
	public void tearPostrequest() {
		test.assignAuthor(System.getProperty("user.name"));
		test.assignDevice(System.getProperty("os.name"));
		reports.flush();
	}
	

}
