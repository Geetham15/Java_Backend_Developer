package com.example.playwright.pages;

import com.example.playwright.utils.ConfigReader;
import com.microsoft.playwright.Page;

public class LoginPage {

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
		page.navigate(ConfigReader.getRequiredProperty("baseUrl"));
	}

	// Enter username
	public void enterUsername(String username) {
		page.locator(usernameField).fill(username);
	}

	// Enter password
	public void enterPassword(String password) {
		page.locator(passwordField).fill(password);
	}

	// Click login button
	public void clickLogin() {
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
