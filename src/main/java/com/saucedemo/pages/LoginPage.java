package com.saucedemo.pages;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
	
	private WebDriver driver;
	private Alert alt;
	
	public LoginPage(WebDriver driver){
		this.driver=driver;
	}
	
	private By username=By.id("user-name");
	private By password=By.id("password");
	private By loginButton =By.id("login-button");
	//error
	private By errormsg=By.tagName("h3");
	private By errorbtn=By.className("error-button");
	
	public void login(String userinputname,String inputpassword) {
		CommonPage.senddata(driver,username,userinputname);
		CommonPage.senddata(driver,password,inputpassword);
		CommonPage.clicks(driver,loginButton);	
		
	}
	
	public boolean checkLoginErrorMessage() {
		String errormessage=driver.findElement(errormsg).getText();
		CommonPage.clicks(driver,errorbtn);	
		if(errormessage!=null) {
			return true;
		}
		return false;
	}

}
