package com.saucedemo.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.saucedemo.utils.WebDriverWaitsUtils;

public class CheckOutPage {

	WebDriver driver;
	
	public CheckOutPage(WebDriver driver) {
		this.driver=driver;
	}
	
	private By title=By.className("title");
	private By fnmae=By.id("first-name");
	private By lname=By.id("last-name");
	private By postcal=By.id("postal-code");
	private By errormsg=By.tagName("h3");
	private By continuebtn=By.id("continue");
	
	//checkout page - 
	
	private By eachitemPrices=By.xpath("//div[@class='cart_list']//div[@class='inventory_item_price']");
	private By totalItemPrice=By.xpath("//div[@class='summary_subtotal_label']");
	
	//finish button
	private By finish=By.id("finish");
	
	//checkout complete
	private By completemsg=By.className("complete-header");
	
	//pagename
	public String getPageName() {
		return driver.findElement(title).getText();
	}
	
	//fill the form
	public void fillForm(String firstName,String lastName,String postalcode) {
		CommonPage.senddata(driver,fnmae,firstName);
		CommonPage.senddata(driver,lname,lastName);
		CommonPage.senddata(driver,postcal,postalcode);
		CommonPage.clicks(driver, continuebtn);
	}
	
	//for error check
	public String checkforErrorMsg() {
		return driver.findElement(errormsg).getText();
	}
	
	public boolean checkErrorPresence() {
		if(checkforErrorMsg()!=null)
			return true;
		return false;
	}
	
	//replace All to replcae non numeric characters
	
	public Double getNumbers(String value) {
		value=value.replaceAll("[^0-9.]", "");
		//System.out.println(value);
		return Double.parseDouble(value);
		
	}
	//check for item present before checkout
	public int checkforItemBeforeCheckout() {
		return driver.findElements(eachitemPrices).size();
	}
	
	//calculate the totalprice
	public double calculateItemPrice() {
		double totalprice=0;
		List<WebElement> element=driver.findElements(eachitemPrices);
		for(WebElement ele:element) {
			totalprice+=getNumbers(ele.getText());
		}
		return totalprice;
		
	}
	
	//get the total price
	public double getTotalPrice() {
		return getNumbers(driver.findElement(totalItemPrice).getText());
	}
	
	//click on finish button
	public void clickOnFinish() {
		WebDriverWaitsUtils.ScrollandClick(driver,finish);
		CommonPage.clicks(driver, finish);
	}
	
	//fetch the order success message
	public String getOrderMessage() {
		return driver.findElement(completemsg).getText();
	}
}
