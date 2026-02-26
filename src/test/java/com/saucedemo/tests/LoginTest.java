package com.saucedemo.tests;

import org.openqa.selenium.TimeoutException;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.saucedemo.pages.CommonPage;
import com.saucedemo.utils.ExcelReader;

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
		CommonPage.refreshPage(getDriver());
		loginpage.login(username, password);
		if(username !=null && password!=null) {
			//wait for minute
			try {
				searchpage.checkforLogin();
				searchpage.Logout();
			}
			catch(Exception e) {
				
				Assert.assertTrue(loginpage.checkLoginErrorMessage(), "User able to login with wrong creditionals");
				
			}
			
		}
		else if(username==null) {
			Assert.assertTrue(loginpage.checkLoginErrorMessage(), "User able to login with username being null");
			//CommonPage.refreshPage(driver);
		}
		else if(password==null){
			Assert.assertTrue(loginpage.checkLoginErrorMessage(), "User able to login with password being null");
			//CommonPage.refreshPage(driver);
		}
		else {
			Assert.assertTrue(loginpage.checkLoginErrorMessage(), "User able to login with username & password being null");
			//CommonPage.refreshPage(driver);
		}
			
		
	}

}
