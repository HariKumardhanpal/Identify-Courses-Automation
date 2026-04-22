package com.automationAPI.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class EnterprisePage extends BasePage {

    public EnterprisePage(WebDriver driver) { super(driver); }

    @FindBy(xpath = "//span[text()='Contact sales']")
    private WebElement contactSalesBtn;

    @FindBy(xpath = "//input[@id='Email']")
    private WebElement emailInput;

    @FindBy(xpath = "//input[@id='Phone']")
    private WebElement phoneInput;

    @FindBy(xpath = "//div[@id='ValidMsgEmail']")
    private WebElement errorMessage;

    public void clickContactSales() {
        wait.until(ExpectedConditions.elementToBeClickable(contactSalesBtn)).click();
    }

    public void submitInvalidEmail(String email) {
        wait.until(ExpectedConditions.visibilityOf(emailInput)).sendKeys(email);
        phoneInput.click(); // Trigger validation by changing focus
        emailInput.click();
    }

    public String getErrorMessage() {
        return wait.until(ExpectedConditions.visibilityOf(errorMessage)).getText();
    }
}