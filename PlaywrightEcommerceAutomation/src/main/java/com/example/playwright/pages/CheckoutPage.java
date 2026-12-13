package com.example.playwright.pages;

import org.apache.logging.log4j.Logger;

import com.example.playwright.utils.LoggerUtil;
import com.microsoft.playwright.Page;

import io.qameta.allure.Step;

public class CheckoutPage {

	private static final Logger logger =
	        LoggerUtil.getLogger(CheckoutPage.class);
	
	private final Page page;

    public CheckoutPage(Page page) {
        this.page = page;
    }
    
    private final String firstNameField = "#first-name";
    private final String lastNameField = "#last-name";
    private final String postalCodeField = "#postal-code";
    private final String continueButton = "#continue";
    private final String finishButton = "#finish";
    private final String confirmationMessage = ".complete-header";
    
    @Step("Enter first name")
    public void enterFirstName(String firstName) {
    	page.locator(firstNameField).waitFor();
        page.locator(firstNameField).fill(firstName);
        String actualValue =
                page.locator(firstNameField).inputValue();

            logger.info("Browser: WebKit - First name entered: {}", actualValue);

            if (!firstName.equals(actualValue)) {
                throw new AssertionError(
                    "First name was not entered correctly. Expected: "
                    + firstName + ", Actual: " + actualValue
                );
            }
    }

    @Step("Enter last name")
    public void enterLastName(String lastName) {
        page.locator(lastNameField).fill(lastName);
    }

    @Step("Enter postal code")
    public void enterPostalCode(String postalCode) {
        page.locator(postalCodeField).fill(postalCode);
    }

    @Step("Click checkout Continue button")
    public void clickContinue() {
    	
    	logger.info("Verifying checkout fields before submission");

        logger.info("First name: {}",
            page.locator(firstNameField).inputValue());

        logger.info("Last name: {}",
            page.locator(lastNameField).inputValue());

        logger.info("Postal code: {}",
            page.locator(postalCodeField).inputValue());
        logger.info("Clicking checkout Continue button");
        page.locator(continueButton).click();
        page.waitForURL("**/checkout-step-two.html");
    }

    @Step("Fill checkout information")
    public void fillCheckoutInformation(
            String firstName, String lastName, String postalCode) {

    	logger.info("Entering checkout information");
        enterFirstName(firstName);
        enterLastName(lastName);
        enterPostalCode(postalCode);
        logger.info("Submitting checkout information");
        
        clickContinue();
    }
    
    public String getCheckoutErrorMessage() {
        return page.locator("[data-test='error']").textContent();
    }
    
    public String getTotalPrice() {
        return page.locator(".summary_total_label").textContent();
    }

    @Step("Click Finish to complete the order")
    public void clickFinish() {
    	logger.info("Completing the order");
        page.locator(finishButton).click();
    }

    @Step("Retrieve order confirmation message")
    public String getConfirmationMessage() {
    	logger.info("Retrieving order confirmation message");
        return page.locator(confirmationMessage).textContent();
    }
}
