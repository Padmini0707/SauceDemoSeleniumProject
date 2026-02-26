package com.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CommonPage {
	//common methods
	
	public static void clicks(WebDriver driver,By element) {
		driver.findElement(element).click();
	}
	
	public static void senddata(WebDriver driver,By element,String input) {
		driver.findElement(element).sendKeys(input);	
		}
	
	public static void refreshPage(WebDriver driver) {
		driver.navigate().refresh();
	}
	
	public static String getPageTitle(WebDriver driver) {
		return driver.getTitle();
	}

	public static String getPageUrl(WebDriver driver) {
		return driver.getCurrentUrl();
	}
}
