package com.example.playwright.base;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.microsoft.playwright.*;

public class BaseTest {

	protected Playwright playwright;
	protected Browser browser;
	protected BrowserContext context;
	protected Page page;

	@BeforeMethod
	public void setUp() {
		playwright = Playwright.create();
		browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
		context = browser.newContext();
		page = context.newPage();
	}

	@AfterMethod
	public void tearDown() {

		if (context != null) {
			context.clock();
		}
		if (browser != null) {
			browser.close();
		}

		if (playwright != null) {
			playwright.close();
		}
	}

}
