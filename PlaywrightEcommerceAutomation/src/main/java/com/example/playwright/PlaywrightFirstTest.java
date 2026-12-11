package com.example.playwright;

import java.util.Scanner;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.AriaRole;

public class PlaywrightFirstTest {

	public static void main(String[] args) {

		try(Playwright playwright = Playwright.create()) {
			
			Browser browser = playwright.chromium().launch(
					new BrowserType.LaunchOptions()
					.setHeadless(false)
					);
			Page page = browser.newPage();
			
			page.navigate("https://www.saucedemo.com/");
			
			System.out.println("Page title: " + page.title());
			
			System.out.println("Current URL: " + page.url());
			
			//browser.close();
			
			//Locate username and enter value
			page.getByPlaceholder("Username").fill("standard_user");
			
			//Locate password and enter value
			page.getByPlaceholder("Password").fill("secret_sauce");
			
			//Locate login button and click
			page.getByRole(
					AriaRole.BUTTON,
					new Page.GetByRoleOptions().setName("Login")
					).click();
			
			if (page.locator("[data-test='error']").isVisible()) {
			    System.out.println(
			        "Login error: " +
			        page.locator("[data-test='error']").textContent()
			    );
			}
			
			// Verify successful login
			boolean isProductListVisible = 
					page.locator(".inventory_list").isVisible();
			
			page.waitForSelector(".inventory_list");
			
			System.out.println("Product list visible: " + isProductListVisible);
			System.out.println("Product count: "
			        + page.locator(".inventory_item").count());
			
			System.out.println("Current URL: " + page.url());

			// Keep browser open while debugging
			/*
			Scanner scanner = new Scanner(System.in);
			System.out.println("Press Enter to close the broser.... ");
			scanner.nextLine();
			browser.close();
			playwright.close();
			scanner.close();
			*/
		}

	}

}
