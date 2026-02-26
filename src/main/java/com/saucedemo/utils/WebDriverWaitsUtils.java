package com.saucedemo.utils;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebDriverWaitsUtils {
	
	public static void handleLoginAlert(WebDriver driver) {
		WebDriverWait waits=new WebDriverWait(driver,Duration.ofSeconds(20));
		try {
			Alert alert=waits.until(ExpectedConditions.alertIsPresent());
			alert.accept();
		}
		catch(TimeoutException e){
			System.out.println("Alert Not Appeared Continue...");
		}
	}
	
	public static void waitforElementVisibility(WebDriver driver,By element) {
		WebDriverWait waits=new WebDriverWait(driver,Duration.ofSeconds(10));
		
		waits.until(ExpectedConditions.visibilityOfElementLocated(element));
	}
	
	//wait for button to appear before click
	public static void waitforButtonTobeInteractable(WebDriver driver,By element) {
		WebDriverWait waits=new WebDriverWait(driver,Duration.ofSeconds(10));
		waits.until(ExpectedConditions.elementToBeClickable(element));
	}

	//javascript to scrollinto view and then click
	public static void ScrollandClick(WebDriver driver,By locator) {
		JavascriptExecutor js=(JavascriptExecutor)driver;
		
		js.executeScript("arguments[0].scrollIntoView(true);", driver.findElement(locator));
	}
}
