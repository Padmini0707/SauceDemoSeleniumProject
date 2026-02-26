package com.saucedemo.tests;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.saucedemo.config.DriverFactory;
import com.saucedemo.pages.CartPage;
import com.saucedemo.pages.CheckOutPage;
import com.saucedemo.pages.LoginPage;
import com.saucedemo.pages.SearchPage;
import com.saucedemo.utils.ConfigReader;
import com.saucedemo.utils.ExtentReporter;

public class BaseTest {
	
	ThreadLocal<WebDriver> tdriver=new ThreadLocal<>();
	ThreadLocal<ExtentReports> report=new ThreadLocal<>();
	ThreadLocal<ExtentTest> tests=new ThreadLocal<>();
	WebDriver driver=null;
	protected ExtentReports reports=null;
	protected ExtentTest test=null;
	LoginPage loginpage=null;
	SearchPage searchpage=null;
	CartPage cartpage=null;
	CheckOutPage checkout=null;
	
	
	public void setUpDriver(WebDriver driver) {
		tdriver.set(driver);
	}
	
	public WebDriver getDriver() {
		return tdriver.get();
	}
	
	
	public void setUpReport(ExtentReports reports) {
		report.set(reports);
	}
	
	public ExtentReports getReport() {
		return report.get();
	}
	
	public void setUpTest(ExtentTest test) {
		tests.set(test);
	}
	
	public ExtentTest getTest() {
		return tests.get();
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
		checkout=new CheckOutPage(getDriver());
	}
	
	@AfterClass
	public void tearDown() {
		getDriver().quit();
		tdriver.remove();
		loginpage=null;
		searchpage=null;
		cartpage=null;
		checkout=null;
	}
	
	
	//@AfterSuite
	public void tearPostrequest() {
		test.assignAuthor(System.getProperty("user.name"));
		test.assignDevice(System.getProperty("os.name"));
		getReport().flush();
	}
	
	
	

}
