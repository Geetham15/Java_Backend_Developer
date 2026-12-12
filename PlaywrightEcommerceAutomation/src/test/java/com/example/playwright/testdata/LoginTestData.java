package com.example.playwright.testdata;

import org.testng.annotations.DataProvider;

public class LoginTestData {

	@DataProvider(name = "invalidLoginData")
	public Object[][] invalidLoginData() {

		return new Object[][] {
				{ "standard_user", "wrong_password",
						"Epic sadface: Username and password do not match any user in this service" },
				{ "invalid_user", "secret_sauce",
						"Epic sadface: Username and password do not match any user in this service" },
				{ "", "secret_sauce", "Epic sadface: Username is required" },
				{ "standard_user", "", "Epic sadface: Password is required" } };

	}
}
