package com.example.playwright.tests;
import io.qameta.allure.testng.AllureTestNg;


import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.example.playwright.base.BaseTest;
import com.example.playwright.pages.CartPage;
import com.example.playwright.pages.CheckoutPage;
import com.example.playwright.pages.InventoryPage;
import com.example.playwright.pages.LoginPage;
import com.example.playwright.testdata.LoginTestData;
import com.example.playwright.testdata.TestDataReader;
import com.example.playwright.utils.LoggerUtil;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

/*
 * Login -> Product Inventory -> Shopping cart -> Checkout Information -> Checkout overview -> Order completion
 */
@Listeners(AllureTestNg.class)
public class PlaywrightFirstTest extends BaseTest {

	@Test(
		    description = "Verify user can view all products after successful login"
			)
	public void verifyProductListing() {

		String username = TestDataReader.getTestData("valid.username");
		String password = TestDataReader.getTestData("valid.password");
		
		LoginPage loginPage = new LoginPage(page);
		loginPage.navigateToLoginPage();
		loginPage.login(username, password);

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
	@Epic("E-commerce Application")
	@Feature("Login")
	@Story("Invalid login credentials")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Verify that the application displays an appropriate error message "
	        + "when a user attempts to log in with an invalid password.")
	public void verifyInvalidLogin(String username, String password, String expectedErrorMessage) {
		LoginPage loginPage = new LoginPage(page);
		loginPage.navigateToLoginPage();
		loginPage.login(username, password);
		
		// Verify error message is displayed
		assertThat(page.locator("[data-test='error']")).isVisible();
			
		// Retrieve actual error message
		String actualErrorMessage = loginPage.getLoginErrorMessage();

		Assert.assertEquals(actualErrorMessage, expectedErrorMessage, "Incorrect login error message");
		
		Assert.assertTrue(
			    page.locator("[data-test='error']").isVisible(),
			    "Expected an error message for invalid login"
			);
	}
	
	@Test(description="User add product to the cart")
	@Epic("E-commerce Application")
	@Feature("Add Product to cart")
	@Story("Invalid login credentials")
	@Severity(SeverityLevel.CRITICAL)
	@Description("Verify user added one item to the cart and the product is Sauce Labs Backpack")
	public void verifyUserCanAddProductToCart() {

		String username = TestDataReader.getTestData("valid.username");
		String password = TestDataReader.getTestData("valid.password");
		
	    // Login
	    LoginPage loginPage = new LoginPage(page);

	    loginPage.navigateToLoginPage();
	    loginPage.login(username, password);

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
	    //Playwright auto-retrying assertion.It keeps checking visiblity until the condition
	    // suceeds or the timeout expires.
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
	
	@Test
	public void verifyUserCanProceedToCheckoutOverview() {
		
		String username = TestDataReader.getTestData("valid.username");
		String password = TestDataReader.getTestData("valid.password");

	    LoginPage loginPage = new LoginPage(page);
	    loginPage.navigateToLoginPage();
	    loginPage.login(username, password);

	    InventoryPage inventoryPage = new InventoryPage(page);
	    inventoryPage.addBackpackToCart();
	    inventoryPage.openCart();

	    CartPage cartPage = new CartPage(page);

	    assertThat(page.locator(".cart_item")).hasCount(1);

	    // Click Checkout
	    page.locator("#checkout").click();

	    // Enter checkout information
	    CheckoutPage checkoutPage = new CheckoutPage(page);

	    checkoutPage.fillCheckoutInformation(
	        "Geetha",
	        "Anandakumaran",
	        "T2P 1J9"
	    );

	    // Verify checkout overview page
	    assertThat(page).hasURL(
	        "https://www.saucedemo.com/checkout-step-two.html"
	    );

	    // Verify product in checkout overview
	    assertThat(page.locator(".inventory_item_name"))
	        .hasText("Sauce Labs Backpack");
	}
	
	@Test
	public void verifyUserCanCompleteOrder() {
		
		String username = TestDataReader.getTestData("valid.username");
		String password = TestDataReader.getTestData("valid.password");

	    LoginPage loginPage = new LoginPage(page);
	    loginPage.navigateToLoginPage();
	    loginPage.login(username, password);

	    InventoryPage inventoryPage = new InventoryPage(page);
	    inventoryPage.addBackpackToCart();
	    inventoryPage.openCart();

	    page.locator("#checkout").click();

	    CheckoutPage checkoutPage = new CheckoutPage(page);

	    checkoutPage.fillCheckoutInformation(
	        "Geetha",
	        "Anandakumaran",
	        "T2P 1J9"
	    );
	    
	    if (page.locator("[data-test='error']").isVisible()) {
	    	String errorMessage = checkoutPage.getCheckoutErrorMessage();

	        Assert.fail("Checkout failed: " + errorMessage);
	    }

	    // Verify checkout overview
	    assertThat(page).hasURL(
	        "https://www.saucedemo.com/checkout-step-two.html"
	    );

	    assertThat(page.locator(".inventory_item_name"))
	        .hasText("Sauce Labs Backpack");

	    // Verify total price
	    String totalPrice = checkoutPage.getTotalPrice();

	    Assert.assertTrue(
	        totalPrice.contains("$"),
	        "Total price should be displayed"
	    );

	    // Finish order
	    checkoutPage.clickFinish();

	    // Verify order confirmation
	    assertThat(page.locator(".complete-header"))
	        .hasText("Thank you for your order!");

	    Assert.assertEquals(
	        checkoutPage.getConfirmationMessage(),
	        "Thank you for your order!",
	        "Order confirmation message is incorrect"
	    );
	}
	
	/*
	@Test
	public void verifyScreenshotOnFailure() {

	    page.navigate(
	        ConfigReader.getRequiredProperty("baseUrl")
	    );

	    Assert.fail("Intentional failure to test screenshot capture");
	}
	*/
	
	@Test
	public void verifyLoggerConfiguration() {

	    Logger logger = LoggerUtil.getLogger(
	        PlaywrightFirstTest.class
	    );

	    logger.info("Playwright automation test started");
	    logger.debug("This is a debug message");
	    logger.warn("This is a warning message");
	    logger.error("This is an error message");
	}
	//you can see the messages in target/logs/automation.log
	
	
	@Test
	public void verifyAllureFailureScreenshot() {

		Logger logger = LoggerUtil.getLogger(
		        PlaywrightFirstTest.class
		    );

	    Assert.fail("Intentional failure to verify screenshot attachment");
	}
	
}
