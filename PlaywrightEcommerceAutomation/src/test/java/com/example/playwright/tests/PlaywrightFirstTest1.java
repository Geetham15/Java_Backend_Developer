package com.example.playwright.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class PlaywrightFirstTest1 {

	@Test
	public void verifyProductListing() {

		try (Playwright playwright = Playwright.create()) {

			Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
			Page page = browser.newPage();
			page.navigate("https://www.saucedemo.com/");

			page.getByPlaceholder("Username").fill("standard_user");
			page.getByPlaceholder("Password").fill("secret_sauce");

			page.locator("#login-button").click();

			page.waitForSelector(".inventory_list");

			Assert.assertEquals(page.locator(".inventory_item").count(), 6, "Expected 6 products on inventory page");
			
			browser.close();
		}
	}
}
