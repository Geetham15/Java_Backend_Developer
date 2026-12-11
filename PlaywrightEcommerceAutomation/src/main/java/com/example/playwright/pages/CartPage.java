package com.example.playwright.pages;

import com.microsoft.playwright.Page;

public class CartPage {
	
	private final Page page;
	
	public CartPage(Page page) {
		this.page = page;
	}
	
	// Locator for cart items
    private final String cartItems = ".cart_item";

    // Locator for product name
    private final String productName = ".inventory_item_name";
    
    // Return number of products in cart
	public int getCartItemCount() {
		return page.locator(cartItems).count();
	}

	// Return product name
	public String getCartItemName() {
		return page.locator(productName).textContent(); //innerText()
	}
}
