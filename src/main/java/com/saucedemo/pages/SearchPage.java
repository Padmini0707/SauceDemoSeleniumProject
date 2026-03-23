package com.saucedemo.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import com.saucedemo.utils.WebDriverWaitsUtils;

public class SearchPage {
	private WebDriver driver;
	
	public SearchPage(WebDriver driver) {
		this.driver=driver;
	}
	private String productlist="//div[@class='inventory_list']//div[@class='inventory_item_label']";
	private String names="/a";
	private String addtocartbuttons="/following-sibling::div/button";
	private By menuicon=By.id("react-burger-menu-btn");
	private By logoutbutton=By.id("logout_sidebar_link");
	private By closeicon=By.id("react-burger-cross-btn");
	private By carticon=By.cssSelector(".shopping_cart_link");
	private By dropdown=By.className("product_sort_container");
	private By listofProductNames=By.xpath(productlist+names);
	private By listofcart=By.xpath(productlist+addtocartbuttons);
	
	private By title=By.className("title");
	//logout button
	public void Logout() {
		WebDriverWaitsUtils.ScrollandClick(driver,menuicon);
		CommonPage.clicks(driver, menuicon);
		WebDriverWaitsUtils.waitforButtonTobeInteractable(driver, logoutbutton);
		CommonPage.clicks(driver, logoutbutton);
	}
	
	public void checkforLogin() {
		WebDriverWaitsUtils.waitforElementVisibility(driver, title);
	}

	
	//dropdown
	public void arrageProducts(String optionName) {
		WebElement dropdownBar=driver.findElement(dropdown);
		Select option=new Select(dropdownBar);
		option.selectByVisibleText(optionName);
	}
	
	//Add items to cart
	public void addToCart(String productName) {
		List<WebElement> allProductList=driver.findElements(listofProductNames);
		List<WebElement> allProduct=driver.findElements(listofcart);
		for(int i=0;i<allProductList.size();i++) {
			if(allProductList.get(i).getText().equalsIgnoreCase(productName)) {
				System.out.println(allProductList.get(i).getText());
				allProduct.get(i).click();
				break;
			}
		}
		
	}
	
	//click on cartIcon
	public void clickOnCartIcon() {
		CommonPage.clicks(driver, carticon);
	}
}
