package com.saucedemo.config;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.safari.SafariDriver;
import org.openqa.selenium.safari.SafariOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DriverFactory {
	
	
	public static WebDriver intializeDriver(String browser) {
		
		WebDriver driver;
		
		if(browser.equalsIgnoreCase("chrome")) {
			WebDriverManager.chromedriver().setup();
			ChromeOptions options=new ChromeOptions();
			options.addArguments("--disable-save-password-bubble");
			options.addArguments("--disable-notifications");
			options.addArguments("--incognito");
			driver=new ChromeDriver(options);
		}
		
		else if(browser.equalsIgnoreCase("edge")) {
			WebDriverManager.edgedriver().setup();
			EdgeOptions options=new EdgeOptions();
			options.addArguments("--disable-save-password-bubble");
			options.addArguments("--disable-notifications");
			options.addArguments("--incgnito");
			driver=new EdgeDriver(options);
		}
		
		else {
			throw new IllegalArgumentException("Browser option Not Found Please Check...");
		}
		
		return driver;
	}
	


}
