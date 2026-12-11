package com.example.playwright.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.example.playwright.base.BaseTest;
import com.example.playwright.pages.CartPage;
import com.example.playwright.pages.InventoryPage;
import com.example.playwright.pages.LoginPage;
import com.example.playwright.testdata.LoginTestData;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class PlaywrightFirstTest extends BaseTest {

	@Test(
		    description = "Verify user can view all products after successful login"
			)
	public void verifyProductListing() {

		LoginPage loginPage = new LoginPage(page);
		loginPage.navigateToLoginPage();
		loginPage.login("standard_user", "secret_sauce");

		InventoryPage inventoryPage = new InventoryPage(page);

		// Verify inventory page is displayed
		assertThat(page.locator(".inventory_list")).isVisible();

		// page.waitForSelector(".inventory_list");

		Assert.assertEquals(inventoryPage.getProductCount(), 6, "Expected 6 products on inventory page");		

	}
	
	@Test(
			description = "Verify login fails with invalid credentials",
			dataProvider = "invalidLoginData",
		    dataProviderClass = LoginTestData.class
			)
	public void verifyInvalidLogin(String username, String password) {
		LoginPage loginPage = new LoginPage(page);
		loginPage.navigateToLoginPage();
		loginPage.login("standard_user", "wrongpassword");
		
		// Verify error message is displayed
		assertThat(page.locator("[data-test='error']")).isVisible();
			
		// Retrieve actual error message
		String actualErrorMessage = loginPage.getLoginErrorMessage();
		String expectedErrorMessage = "Epic sadface: Username and password do not match any user in this service";
		Assert.assertEquals(actualErrorMessage, expectedErrorMessage, "Incorrect login error message");
		
		Assert.assertTrue(
			    page.locator("[data-test='error']").isVisible(),
			    "Expected an error message for invalid login"
			);
	}
	
	@Test
	public void verifyUserCanAddProductToCart() {

	    // Login
	    LoginPage loginPage = new LoginPage(page);

	    loginPage.navigateToLoginPage();
	    loginPage.login("standard_user", "secret_sauce");

	    // Add product to cart
	    InventoryPage inventoryPage = new InventoryPage(page);

	    inventoryPage.addBackpackToCart();

	    // Wait until the cart badge displays 1
	    assertThat(page.locator(".shopping_cart_badge"))
	            .hasText("1");
	    
	    // Open shopping cart
	    inventoryPage.openCart();
	    
	    // Verify cart details
	    CartPage cartPage = new CartPage(page);
	    
	    // Wait until exactly one cart item appears
	    //Playwright auto-retrying assertion
	    assertThat(page.locator(".cart_item")).hasCount(1);
	    
	   /* count() - returns current count immediately.It does not automatically wait for the expected no of elements.
	    Assert.assertEquals(
	        cartPage.getCartItemCount(),
	        1,
	        "Expected one product in shopping cart"
	    );
		*/
	    
	    // Verify product name
	    Assert.assertEquals(
	        cartPage.getCartItemName(),
	        "Sauce Labs Backpack",
	        "Incorrect product in shopping cart"
	    );
	}
}
//assertThat () - playwright assertThat() provides auto- retrying assertions.. It keeps checking visiblity until the condition
// suceeds or the timeout expires.
