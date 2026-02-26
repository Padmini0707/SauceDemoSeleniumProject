package com.saucedemo.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class CartPage {
	
	private WebDriver driver;
	
	public CartPage(WebDriver driver) {
		this.driver=driver;
	}
	
	private String commonxpath="//div[@class='cart_list']//div[@class='cart_item_label']";
	
	private String linkText="/a";
	
	private String cartbutton="//button";
	
	private By checkout=By.id("checkout");
	private By shopping=By.id("continue-shopping");
	private String ItemsInCart="";
	//Remove item from the cart
	public void removeItemFromCart(String productName) {
		
		List<WebElement> allProductNames=driver.findElements(By.xpath(commonxpath+linkText));
		List<WebElement> allProducts=driver.findElements(By.xpath(commonxpath+cartbutton));
		
		for(int i=0;i<allProducts.size();i++) {
			if(allProductNames.get(i).getText().equalsIgnoreCase(productName)) {
				ItemsInCart=allProductNames.get(i).getText();
				allProducts.get(i).click();
				break;
			}
		}
		
	}
	
	//continue shopping
	public void continueShopping() {
		CommonPage.clicks(driver, shopping);
	}
	
	//checkout
	
	public void checkout() {
		CommonPage.clicks(driver, checkout);
	}
	
	//check item is in cart page
	public boolean checkforItemCart() {
		if(ItemsInCart!=null)
			return true;
		return false;
	}

}
