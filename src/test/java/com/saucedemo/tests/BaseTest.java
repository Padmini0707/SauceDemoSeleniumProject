package com.saucedemo.tests;

import org.apache.logging.log4j.Logger;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

import com.saucedemo.config.DriverFactory;
import com.saucedemo.pages.CartPage;
import com.saucedemo.pages.CheckOutPage;
import com.saucedemo.pages.LoginPage;
import com.saucedemo.pages.SearchPage;
import com.saucedemo.utils.ConfigReader;
import com.saucedemo.utils.Loggers;

public class BaseTest {
	
	protected Logger logger;
	LoginPage loginpage=null;
	SearchPage searchpage=null;
	CartPage cartpage=null;
	CheckOutPage checkout=null;
	
	@BeforeClass
	@Parameters({"execution","browser","isHeadless"})
	public void setupBrowser(String execution,String browser,String isHeadless) {
		logger=Loggers.assignLogger(this.getClass());
		DriverFactory.setUpDriver(execution,browser,isHeadless);
		logger.info("Driver intialized..");
		DriverFactory.getDriver().manage().window().maximize();
		DriverFactory.getDriver().manage().deleteAllCookies();
		DriverFactory.getDriver().get(ConfigReader.getUrl());
		logger.info("SauceDemo Application launched");
		
		//assign the respective objects
		loginpage=new LoginPage(DriverFactory.getDriver());

		searchpage=new SearchPage(DriverFactory.getDriver());
	
		cartpage=new CartPage(DriverFactory.getDriver());
	
		checkout=new CheckOutPage(DriverFactory.getDriver());
	
	}
	
	@AfterClass
	public void tearDown() {
		DriverFactory.getDriver().quit();
		DriverFactory.removeThread();
		loginpage=null;
		searchpage=null;
		cartpage=null;
		checkout=null;
	}
	

}
