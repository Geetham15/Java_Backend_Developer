package com.example.playwright.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.example.playwright.base.BaseTest;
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
}
//assertThat () - playwright assertThat() provides auto- retrying assertions.. It keeps checking visiblity until the condition
// suceeds or the timeout expires.
