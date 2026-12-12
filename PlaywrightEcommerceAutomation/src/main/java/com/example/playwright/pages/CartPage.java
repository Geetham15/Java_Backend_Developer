package com.example.playwright.pages;

import org.apache.logging.log4j.Logger;
import io.qameta.allure.Step;

import com.example.playwright.utils.LoggerUtil;
import com.microsoft.playwright.Page;

public class CartPage {
	
	private static final Logger logger =
	        LoggerUtil.getLogger(CartPage.class);
	
	private final Page page;
	
	public CartPage(Page page) {
		this.page = page;
	}
	
	// Locator for cart items
    private final String cartItems = ".cart_item";

    // Locator for product name
    private final String productName = ".inventory_item_name";
    
    // Return number of products in cart
    @Step("Get number of products in shopping cart")
	public int getCartItemCount() {
		 logger.info("Getting cart item count");
		return page.locator(cartItems).count();
	}

	// Return product name
    @Step("Get product name from shopping cart")
	public String getCartItemName() {
		logger.info("Getting cart item name");
		return page.locator(productName).textContent(); //innerText()
	}
}
