package com.saucedemo.tests;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.saucedemo.utils.ExcelReader;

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
		loginpage.login(username, password);
		Assert.assertEquals(getDriver().getTitle(), "Swag Labs","Login Failed");
		//select the dropdown
		searchpage.arrageProducts(itemOrder);
		//add item to cart
		searchpage.addToCart(productName);
		//click on cart icon
		searchpage.clickOnCartIcon();
		Assert.assertTrue(cartpage.checkforItemCart(), productName+"Items Not in CartPage");
		//remove item from cart
		cartpage.removeItemFromCart(productName);
		//logout
		searchpage.Logout();
		Assert.assertTrue(true ,"Add Item To Cart Test Failed");
	}
	
	

}
