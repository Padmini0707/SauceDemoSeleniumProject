package com.saucedemo.tests;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.core.Logger;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.saucedemo.config.DriverFactory;
import com.saucedemo.utils.ExcelReader;
import com.saucedemo.utils.ExtentReporter;

public class CartTest extends BaseTest{
	
	
	@DataProvider(name="CartTestData")
	public Object[][] readCartData() {
		try {
			return ExcelReader.fetchTestData("CartData");
		} catch (Exception e) {
			throw new RuntimeException("Not able to read Excel data ",e);
		}
	}
	
	@Test(dataProvider="CartTestData")
	public void addItemToCart(String username,String password,String itemOrder,String productName) {
		ExtentReporter.getTest().info("Add Item To cart Tc : Product ->"+productName);
		loginpage.login(username, password);
		Assert.assertEquals(DriverFactory.getDriver().getTitle(), "Swag Labs","Login Failed");
		ExtentReporter.getTest().pass("Login Success with cred: "+username+"and "+password);
		
		logger.info("Login success for user"+username+"and "+password);
		//select the dropdown
		searchpage.arrageProducts(itemOrder);
		ExtentReporter.getTest().pass("Items Arraged: "+itemOrder);
		
		logger.info("Items Arraged: "+itemOrder);
		//add item to cart
		searchpage.addToCart(productName);
		ExtentReporter.getTest().pass("Items added to cart: "+productName);
		
		logger.info(productName+" Added to cart");
		//click on cart icon
		searchpage.clickOnCartIcon();
		Assert.assertTrue(cartpage.checkforItemCart(), productName+"Items Not in CartPage");
		ExtentReporter.getTest().pass(productName +" present in Cart");
		//remove item from cart
		cartpage.removeItemFromCart(productName);
		logger.info(productName+" Reoved from cart");
		//logout
		searchpage.Logout();
		Assert.assertTrue(true ,"Add Item To Cart Test Failed");
		ExtentReporter.getTest().pass(productName +" Removed from cart and Loggedout");
	}
	

}
