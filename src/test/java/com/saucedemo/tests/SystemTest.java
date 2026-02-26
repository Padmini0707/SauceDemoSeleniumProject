package com.saucedemo.tests;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.saucedemo.pages.CommonPage;
import com.saucedemo.utils.ExcelReader;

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
		test=getReport().createTest("EndToEnd E-commerce Flow Testcase ");
		setUpTest(test);
		//login to application
		loginpage.login(username, password);
		Assert.assertEquals(CommonPage.getPageTitle(getDriver()), "Swag Labs","Login Failed");
		getTest().pass("Login Success with cred: "+username+"and "+password);
		//add product to cart
		searchpage.addToCart(productName);
		getTest().pass("Items added to cart: "+productName);
		//navigate from search page to cart
		searchpage.clickOnCartIcon();
		
		//Assert user on cart page
		Assert.assertEquals(CommonPage.getPageUrl(getDriver()), "https://www.saucedemo.com/cart.html","User not navigated to cart page");
		getTest().pass(productName +" present in Cart");
		//click on checkout
		cartpage.checkout();
		Assert.assertEquals(checkout.getPageName(),"Checkout: Your Information","User not navigated to Personal Details Form");
		getTest().pass("Checkout Successful");
		
		int zip=Integer.parseInt(postalcode);
		postalcode.valueOf(zip);
		//fill the user details for purchase
		checkout.fillForm(fname, lname, postalcode);
		
		//check for mandatory fields being null
		if(fname.isEmpty() || lname.isEmpty() || postalcode.isEmpty()) {
			Assert.assertTrue(checkout.checkErrorPresence(), "User able to proceed with either of three mandatory details");
			getTest().pass("Test case Failed dueto " +checkout.checkforErrorMsg());
			searchpage.Logout();
		}
		
		//check for the item inside cart before place order
		if(checkout.checkforItemBeforeCheckout()==0) {
			checkout.clickOnFinish();
			Assert.assertEquals(CommonPage.getPageUrl(getDriver()), "https://www.saucedemo.com/checkout-step-two.html","User able to place order without any item");
			
			//searchpage.Logout();
		}
		
		//check for the totalprice
		
		Assert.assertEquals(checkout.calculateItemPrice(), checkout.getTotalPrice(),"Total Price Mismatch");
		getTest().pass("calculated Price : "+checkout.calculateItemPrice()+" and Total Price : "+checkout.getTotalPrice()+" are Equal");
		checkout.clickOnFinish();
		
		Assert.assertEquals(checkout.getOrderMessage(),"Thank you for your order!","User not able to place order");
		getTest().pass("Order Placed for : "+productName);
		//searchpage.Logout();
	}
	
	
	@Test(dataProvider="adhoctestData")
	public void negativeOrderPlaceTestcase(String username,String password,String productName,String fname,String lname,String postalcode) {
		test=getReport().createTest("Adhoc TestCase - with No product ");
		setUpTest(test);
		//login to application
		productName="";
		loginpage.login(username, password);
		Assert.assertEquals(CommonPage.getPageTitle(getDriver()), "Swag Labs","Login Failed");
		getTest().pass("Login Success with cred: "+username+"and "+password);
		//click on cart
		
		searchpage.clickOnCartIcon();
		
		//click on checkout
		cartpage.checkout();
		Assert.assertEquals(checkout.getPageName(),"Checkout: Your Information","User not navigated to Personal Details Form");
		
		int zip=Integer.parseInt(postalcode);
		postalcode.valueOf(zip);
		//fill the user details for purchase
		checkout.fillForm(fname, lname, postalcode);
		
		checkout.clickOnFinish();
		Assert.assertNotEquals(checkout.getOrderMessage(),"Thank you for your order!","User able to place order without item");
		getTest().pass("User not able to place the order with No ProductName");
		//searchpage.Logout();
		
	}
	
	@AfterMethod
	public void logout() {
		searchpage.Logout();
	}

}
