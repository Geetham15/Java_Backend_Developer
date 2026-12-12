package com.example.playwright.pages;

import org.apache.logging.log4j.Logger;

import com.example.playwright.utils.ConfigReader;
import com.example.playwright.utils.LoggerUtil;
import com.microsoft.playwright.Page;

public class LoginPage {

	private static final Logger logger =
	        LoggerUtil.getLogger(LoginPage.class);
	
	// Page reference
	private final Page page;

	// Constructor
	public LoginPage(Page page) {
		this.page = page;
	}

	// Locators
	private final String usernameField = "#user-name";
	private final String passwordField = "#password";
	private final String loginButton = "#login-button";

	// Navigate to application
	public void navigateToLoginPage() {
		logger.info("Navigating to SauceDemo login page");
		page.navigate(ConfigReader.getRequiredProperty("baseUrl"));
	}

	// Enter username
	public void enterUsername(String username) {
		logger.info("Entering username");
		page.locator(usernameField).fill(username);
	}

	// Enter password
	public void enterPassword(String password) {
		page.locator(passwordField).fill(password);
	}

	// Click login button
	public void clickLogin() {
		logger.info("Clicking login button");
		page.locator(loginButton).click();
	}

	// Reusable login method
	public void login(String username, String password) {
		enterUsername(username);
		enterPassword(password);
		clickLogin();
	}

	public String getLoginErrorMessage() {
	   return page.locator("[data-test='error']").textContent();
	}
}
