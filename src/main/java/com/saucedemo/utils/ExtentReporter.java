package com.saucedemo.utils;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentReporter {
	private static String datetime=new SimpleDateFormat("YYYYMMDDHHMMSS").format(new Date());
	private static String reportFilePath="\\reports\\SaucedemoReport_"+datetime+".html";
	private static ExtentSparkReporter spark=null;
	private static ExtentReports report=null;
	
	private static ThreadLocal<ExtentTest> extentTests=new ThreadLocal<>();
	
	public static ExtentReports intializeReport() {
		if(report==null) {
			spark = new ExtentSparkReporter(System.getProperty("user.dir") + reportFilePath);
			report = new ExtentReports();
			report.attachReporter(spark);
			report.setSystemInfo("Username", System.getProperty("user.name"));
			report.setSystemInfo("OS", System.getProperty("os.name"));
			report.setSystemInfo("DateTime", datetime);

			spark.config().setDocumentTitle("Sauce Demo Automation Report");
			spark.config().setReportName("Sauce Demo Automation Report");
			spark.config().setTheme(Theme.STANDARD);
			spark.config().setTimeStampFormat(datetime);
			
		}	
		return report;
	}
	
	public static String getScreenShot(WebDriver driver,String name) {
		TakesScreenshot ts=(TakesScreenshot)driver;
		
		File source=ts.getScreenshotAs(OutputType.FILE);
		
		String destPath=System.getProperty("user.dir")+"\\screenshots\\"+name+"_"+datetime+".png";
		
		try {
			FileUtils.copyFile(source,new File(destPath));
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return destPath;
		
	}
	
	
	//threadlocal Test
	
	public static void createTestcase(ExtentReports reports, String name) {
		extentTests.set(reports.createTest(name));//)
	}
	
	public static ExtentTest getTest() {
		return extentTests.get();
	}
}
