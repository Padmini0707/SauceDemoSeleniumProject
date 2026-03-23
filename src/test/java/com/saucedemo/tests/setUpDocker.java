package com.saucedemo.tests;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

public class setUpDocker {
	
	//@Test(priority=1)
	@BeforeSuite
	public void startDockerGrid() {
		try {
			Runtime.getRuntime().exec("cmd /c start H:\\Selenium_Project\\Padmini_Selenium_Workspace\\SaucedemoProject\\dockerUp.bat");

			//Runtime.getRuntime().exec("cmd/ c start dockerUp.bat");
			Thread.sleep(55000);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		
	}
	//@Test(priority=2)
	@AfterSuite
	public void stopDockerGrid() {
		try {
			Runtime.getRuntime().exec("cmd /c start H:\\Selenium_Project\\Padmini_Selenium_Workspace\\SaucedemoProject\\dockerDown.bat");
		Thread.sleep(5000);
		//close the command prompt
		Runtime.getRuntime().exec("taskkill /f /im cmd.exe");
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		
		
	}

}
