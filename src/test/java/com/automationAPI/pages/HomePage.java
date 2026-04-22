package com.automationAPI.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class HomePage extends BasePage {

    public HomePage(WebDriver driver) { super(driver); }

    @FindBy(xpath = "//*[@id='search-autocomplete-input']")
    private WebElement searchBox;

    @FindBy(xpath = "//span[text()=' Businesses']")
    private WebElement businessLink;

    public void searchFor(String query) {
        wait.until(ExpectedConditions.elementToBeClickable(searchBox)).sendKeys(query, Keys.ENTER);
    }

    public void navigateToEnterprise() {
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[text()=' Businesses']"))).click();
    }
}