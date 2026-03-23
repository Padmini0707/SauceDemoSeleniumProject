package com.saucedemo.tests;



import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.saucedemo.config.DriverFactory;
import com.saucedemo.pages.CommonPage;
import com.saucedemo.utils.ExcelReader;
import com.saucedemo.utils.ExtentReporter;

public class SystemTest extends BaseTest  {

	@DataProvider(name="E2ETestdata")
	public Object[][] SystemTestData()
	{
		try {
			return ExcelReader.fetchTestData("E2ETestData");
		} catch (Exception e) {
			throw new RuntimeException("Execel E2ETestdata sheet cannont be read..");
		}
	}
	
	@DataProvider(name="adhoctestData",indices= {0})
	public Object[][] adhoctestData() {
		try {
			return ExcelReader.fetchTestData("E2ETestData");
		} catch (Exception e) {
			throw new RuntimeException("Execel E2ETestdata sheet cannont be read..");
		}
	}
	
	@Test(dataProvider="E2ETestdata")
	public void EndToEndTest(String username,String password,String productName,String fname,String lname,String postalcode) {
		
		ExtentReporter.getTest().info("EndToEnd E-commerce Flow Testcase ");
		//login to application
		loginpage.login(username, password);
		Assert.assertEquals(CommonPage.getPageTitle(DriverFactory.getDriver()), "Swag Labs","Login Failed");
		ExtentReporter.getTest().pass("Login Success with cred: "+username+"and "+password);
		
		logger.info("Login success for user"+username+"and "+password);
		//add product to cart
		searchpage.addToCart(productName);
		ExtentReporter.getTest().pass("Items added to cart: "+productName);
		
		logger.info(productName+" Added to cart");
		//navigate from search page to cart
		searchpage.clickOnCartIcon();
		
		//Assert user on cart page
		Assert.assertEquals(CommonPage.getPageUrl(DriverFactory.getDriver()), "https://www.saucedemo.com/cart.html","User not navigated to cart page");
		ExtentReporter.getTest().pass(productName +" present in Cart");
		
		logger.info("user navigated to checkout page");
		//click on checkout
		cartpage.checkout();
		Assert.assertEquals(checkout.getPageName(),"Checkout: Your Information","User not navigated to Personal Details Form");
		ExtentReporter.getTest().pass("Checkout Successful");
		
		logger.info("User able to checkout the page");
		
		int zip=Integer.parseInt(postalcode);
		postalcode.valueOf(zip);
		//fill the user details for purchase
		checkout.fillForm(fname, lname, postalcode);
		
		//check for mandatory fields being null
		if(fname.isEmpty() || lname.isEmpty() || postalcode.isEmpty()) {
			Assert.assertTrue(checkout.checkErrorPresence(), "User able to proceed with either of three mandatory details");
			ExtentReporter.getTest().pass("Test case Failed dueto " +checkout.checkforErrorMsg());
			searchpage.Logout();
			logger.info("Personal data like "+fname +", "+lname+" or "+postalcode + "is null hence failed to checkout as expected");
		}
		
		//check for the item inside cart before place order
		if(checkout.checkforItemBeforeCheckout()==0) {
			checkout.clickOnFinish();
			Assert.assertEquals(CommonPage.getPageUrl(DriverFactory.getDriver()), "https://www.saucedemo.com/checkout-step-two.html","User able to place order without any item");
			logger.info("No item in the cart page hence failed to checkout as expected");
			//searchpage.Logout();
		}
		
		//check for the totalprice
		
		Assert.assertEquals(checkout.calculateItemPrice(), checkout.getTotalPrice(),"Total Price Mismatch");
		ExtentReporter.getTest().pass("calculated Price : "+checkout.calculateItemPrice()+" and Total Price : "+checkout.getTotalPrice()+" are Equal");
		checkout.clickOnFinish();
		
		logger.info("Checkout Successful and user able to place the order");
		Assert.assertEquals(checkout.getOrderMessage(),"Thank you for your order!","User not able to place order");
		ExtentReporter.getTest().pass("Order Placed for : "+productName);
		//searchpage.Logout();
	}
	
	
	@Test(dataProvider="adhoctestData")
	public void negativeOrderPlaceTestcase(String username,String password,String productName,String fname,String lname,String postalcode) {
		System.out.println("Adhoc Test");
	//	test=getReport().createTest("Adhoc TestCase - with No product ");
		//setUpTest(test);
		
	//	getTest().info("Adhoc TestCase - with No product ");
		//login to application
		productName="";
		loginpage.login(username, password);
		Assert.assertEquals(CommonPage.getPageTitle(DriverFactory.getDriver()), "Swag Labs","Login Failed");
		
		
		logger.info("Login success for user"+username+"and "+password);
		//click on cart
		
		searchpage.clickOnCartIcon();
		logger.info("User clicked on cart icon without adding item to cart");
		//click on checkout
		cartpage.checkout();
	//	Assert.assertEquals(checkout.getPageName(),"Checkout: Your Information","User not navigated to Personal Details Form");
		logger.info("User able to proceed to personal details section" );
		int zip=Integer.parseInt(postalcode);
		postalcode.valueOf(zip);
		//fill the user details for purchase
		checkout.fillForm(fname, lname, postalcode);
		
		checkout.clickOnFinish();
		Assert.assertNotEquals(checkout.getOrderMessage(),"Thank you for your order!","User able to place order without item");
		ExtentReporter.getTest().pass("User not able to place the order with No ProductName");
		logger.info("User not able to place order without an item as expected");
		//searchpage.Logout();
		
	}
	
	@AfterMethod
	public void logout() {
		searchpage.Logout();
	}

}
