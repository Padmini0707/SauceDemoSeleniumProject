/*package com.saucedemo.listners;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.core.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.saucedemo.config.DriverFactory;
import com.saucedemo.pages.LoginPage;
import com.saucedemo.pages.SearchPage;

public class Demo {
	WebDriver driver;
	LoginPage lpage=null;
	SearchPage spage=null;
	
	private static final Logger logger=(Logger) LogManager.getLogger(Demo.class);
	
	@BeforeMethod
	public void setUp() {
		driver=DriverFactory.intializeDriver("chrome");
		driver.manage().window().maximize();
		lpage=new LoginPage(driver);
		spage=new SearchPage(driver);
		
		
	}
	
	@Test(retryAnalyzer=RetryAnalyzer.class)
	public void login() {
		logger.info("Launching application");
		driver.get("https://www.saucedemo.com/");
		lpage.login("locked_out_user", "secret_sauce");
		logger.info("Logging in");
		spage.checkforLogin();
		logger.error("Error occured..");
	}
	
	@AfterMethod
	public void teardown() {
		driver.quit();
		lpage=null;
		spage=null;
	}
	

}
*/
