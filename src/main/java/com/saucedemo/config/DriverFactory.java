package com.saucedemo.config;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DriverFactory {
	
	private static ThreadLocal<WebDriver> tdriver=new ThreadLocal<>();
	
	public static WebDriver intializeDriver(String executionflag,String browser,String isHeadless) {
		boolean headlessProp = Boolean.parseBoolean(isHeadless);
		
		WebDriver driver=null;
		DesiredCapabilities dc=new DesiredCapabilities();
		
			if(browser.equalsIgnoreCase("chrome")) {
				
				ChromeOptions options=new ChromeOptions();
				if(headlessProp) {
					options.addArguments("--headless=new");				
				}
				options.addArguments("--disable-save-password-bubble");
				options.addArguments("--disable-notifications");
				options.addArguments("--incognito");
				if(executionflag.equalsIgnoreCase("remote")) {
					dc.setBrowserName(browser);
					dc.setCapability(ChromeOptions.CAPABILITY, options);
					try {
						driver=new RemoteWebDriver(new URL("http://localhost:4444/"),dc);
					} catch (MalformedURLException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
				}else {
					WebDriverManager.chromedriver().setup();
					driver=new ChromeDriver(options);
				}
				
			}
			
			else if(browser.equalsIgnoreCase("MicrosoftEdge")) {
				
				EdgeOptions options=new EdgeOptions();
				if(headlessProp) {
					options.addArguments("--headless=new");				
				}
				options.addArguments("--disable-save-password-bubble");
				options.addArguments("--disable-notifications");
				options.addArguments("--incgnito");
				if(executionflag.equalsIgnoreCase("remote")) {
					dc.setBrowserName(browser);
					dc.setCapability(EdgeOptions.CAPABILITY, options);
					try {
						driver=new RemoteWebDriver(new URL("http://localhost:4444/"),dc);
					} catch (MalformedURLException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
				}else {
					WebDriverManager.edgedriver().setup();
					driver=new EdgeDriver(options);
				}
				
			}
			
			else {
				throw new IllegalArgumentException("Browser option Not Found Please Check...");
			}
			
		
		
		return driver;
	}
	
	public static void setUpDriver(String execution,String browser,String isHeadless) {
		tdriver.set(intializeDriver(execution,browser,isHeadless));
	}
	
	public static WebDriver getDriver() {
		return tdriver.get();
	}
	
	public static void removeThread() {
		tdriver.remove();
	}
	
}
