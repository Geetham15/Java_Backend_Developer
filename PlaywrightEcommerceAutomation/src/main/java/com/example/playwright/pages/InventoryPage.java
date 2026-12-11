package com.example.playwright.pages;

import com.microsoft.playwright.Page;

public class InventoryPage {

	private final Page page;
	
	//constructor injection allows the Page object to use the browser tab created by the test.
	public InventoryPage(Page page) {
		this.page = page;
	}
	
	private final String inventoryItem = ".inventory_item";
	
	public int getProductCount() {
		return page.locator(inventoryItem).count();
	}
	
	public void addBackpackToCart() {
		page.locator("[data-test='add-to-cart-sauce-labs-backpack']").click();
	}
	
	public boolean isBackpackAddedToCart() {
	    return page.locator(
	        "[data-test='remove-sauce-labs-backpack']"
	    ).isVisible();
	}
	public void openCart() {
		page.locator(".shopping_cart_link").click();
	}
}
