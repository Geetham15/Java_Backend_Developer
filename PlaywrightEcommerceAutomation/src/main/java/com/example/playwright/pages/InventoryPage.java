package com.example.playwright.pages;

import org.apache.logging.log4j.Logger;

import io.qameta.allure.Step;
import com.example.playwright.utils.LoggerUtil;
import com.microsoft.playwright.Page;

public class InventoryPage {

	private static final Logger logger =
	        LoggerUtil.getLogger(InventoryPage.class);
	
	private final Page page;
	
	//constructor injection allows the Page object to use the browser tab created by the test.
	public InventoryPage(Page page) {
		this.page = page;
	}
	
	private final String inventoryItem = ".inventory_item";
	
	@Step("Get total number of products displayed in inventory")
	public int getProductCount() {
		logger.info("Getting product count from inventory");
		return page.locator(inventoryItem).count();
	}
	
	@Step("Add Sauce Labs Backpack to cart")
	public void addBackpackToCart() {
		logger.info("Adding Sauce Labs Backpack to cart");
		page.locator("[data-test='add-to-cart-sauce-labs-backpack']").click();
	}
	
	@Step("Verify Sauce Labs Backpack was added to cart")
	public boolean isBackpackAddedToCart() {
	    return page.locator(
	        "[data-test='remove-sauce-labs-backpack']"
	    ).isVisible();
	}
	@Step("Open shopping cart")
	public void openCart() {
		 logger.info("Opening shopping cart");
		page.locator(".shopping_cart_link").click();
	}
}
