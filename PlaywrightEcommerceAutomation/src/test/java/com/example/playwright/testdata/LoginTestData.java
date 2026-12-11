package com.example.playwright.testdata;

import org.testng.annotations.DataProvider;

public class LoginTestData {

	@DataProvider(name = "invalidLoginData")
	public Object[][] invalidLoginData() {
		
		return new Object[][] {
			{"standard_user", "wrong_password"},
	        {"invalid_user", "secret_sauce"},
	        {"", "secret_sauce"},
	        {"standard_user", ""}
		};
		
	}
}
