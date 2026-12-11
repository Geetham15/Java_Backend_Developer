package com.example.playwright.pages;

import com.microsoft.playwright.Page;

public class CheckoutPage {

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
    
    public void enterFirstName(String firstName) {
        page.locator(firstNameField).fill(firstName);
    }

    public void enterLastName(String lastName) {
        page.locator(lastNameField).fill(lastName);
    }

    public void enterPostalCode(String postalCode) {
        page.locator(postalCodeField).fill(postalCode);
    }

    public void clickContinue() {
        page.locator(continueButton).click();
    }

    public void fillCheckoutInformation(
            String firstName, String lastName, String postalCode) {

        enterFirstName(firstName);
        enterLastName(lastName);
        enterPostalCode(postalCode);
        clickContinue();
    }
    
    public String getTotalPrice() {
        return page.locator(".summary_total_label").textContent();
    }

    public void clickFinish() {
        page.locator(finishButton).click();
    }

    public String getConfirmationMessage() {
        return page.locator(confirmationMessage).textContent();
    }
}
