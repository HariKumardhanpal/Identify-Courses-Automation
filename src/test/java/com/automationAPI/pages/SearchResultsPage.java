package com.automationAPI.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.util.List;

public class SearchResultsPage extends BasePage {

    public SearchResultsPage(WebDriver driver) { super(driver); }

    @FindBy(xpath = "//div[normalize-space()='Filter & Sort']")
    private WebElement filterBtn;

    @FindBy(xpath = "//button[.//span[text()='Language']]")
    private WebElement languageFilterBtn;

    @FindBy(xpath = "(//span[text()='English'])[1]")
    private WebElement englishCheckbox;

    @FindBy(xpath = "//button[.//span[text()='Level']]")
    private WebElement levelFilterBtn;

    @FindBy(xpath = "//div[@class='cds-checkboxAndRadio-labelText']//span[text()='Beginner']")
    private WebElement beginnerCheckbox;

    @FindBy(xpath = "//button[contains(.,'View')]")
    private WebElement viewResultsBtn;

    @FindBy(css = ".cds-ProductCard-content")
    private List<WebElement> courseCards;

    @FindBy(xpath = "//h3")
    private List<WebElement> languageTitles;

    @FindBy(xpath = "//div[@class='cds-CommonCard-metadata']")
    private List<WebElement> languageDetails;

    public void applyFilters() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        wait.until(ExpectedConditions.visibilityOf(filterBtn)).click();

        // Language Filter
        wait.until(ExpectedConditions.elementToBeClickable(languageFilterBtn));
        js.executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", languageFilterBtn);
        languageFilterBtn.click();
        wait.until(ExpectedConditions.elementToBeClickable(englishCheckbox));
        js.executeScript("arguments[0].click();", englishCheckbox);

        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.className("cds-loading-overlay")));

        // Level Filter
        wait.until(ExpectedConditions.elementToBeClickable(levelFilterBtn));
        js.executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", levelFilterBtn);
        levelFilterBtn.click();
        wait.until(ExpectedConditions.elementToBeClickable(beginnerCheckbox));
        js.executeScript("arguments[0].click();", beginnerCheckbox);

        wait.until(ExpectedConditions.elementToBeClickable(viewResultsBtn)).click();
    }

    public void scrollCountAndExtractTopThree() {
        JavascriptExecutor js = (JavascriptExecutor) driver;

        System.out.println("Initiating bounded scroll (5 iterations) to trigger lazy loading...");

        // 1. Bounded Scroll
        for (int i = 1; i <= 5; i++) {
            long currentHeight = (long) js.executeScript("return document.body.scrollHeight");
            System.out.println("Executing scroll session " + i);
            slowScrollToHeight(currentHeight);

            try {
                // Allow network requests to resolve and DOM to append new nodes
                Thread.sleep(3000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        // 2. Tally Total Count
        int totalLoaded = languageTitles.size();
        System.out.println("\nTotal courses loaded in DOM after 5 scrolls: " + totalLoaded);

        // 3. Extract Top 3 Subset
        int limit = Math.min(3, Math.min(languageTitles.size(), languageDetails.size()));
        System.out.println("\n--- Top " + limit + " Languages ---");

        for (int i = 0; i < limit; i++) {
            String title = languageTitles.get(i).getText();
            String meta = languageDetails.get(i).getText();
            System.out.println((i + 1) + ". " + title);
            System.out.println("   Details: " + meta);
            System.out.println("------------------------------------");
        }
    }

    private void slowScrollToHeight(long targetHeight) {
        JavascriptExecutor js = (JavascriptExecutor) driver;

        long currentPos =
                ((Number) js.executeScript("return window.pageYOffset")).longValue();

        int step = 60;

        while (currentPos < targetHeight) {
            js.executeScript("window.scrollBy(0, arguments[0])", step);
            currentPos += step;
            try {
                Thread.sleep(20);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }


    public void extractTopTwoCourses() {
        wait.until(ExpectedConditions.visibilityOfAllElements(courseCards));
        for (int i = 0; i < 2 && i < courseCards.size(); i++) {
            WebElement card = courseCards.get(i);
            String title = card.findElement(By.tagName("h3")).getText();
            List<WebElement> ratings = card.findElements(By.xpath(".//*[@aria-roledescription='rating']//*[@class='css-4s48ix']"));
            String rating = ratings.isEmpty() ? "No rating" : ratings.get(0).getText();

            System.out.println("Course: " + title + " | Rating: " + rating);
        }
    }

    public int getTotalCourseCount() {
        return languageTitles.size();
    }

    public List<String> getTopThreeLanguageTitles() {
        int limit = Math.min(3, languageTitles.size());
        List<String> titles = new java.util.ArrayList<>();
        for (int i = 0; i < limit; i++) {
            titles.add(languageTitles.get(i).getText());
        }
        return titles;
    }

    // REFACTORED: Returns course info for the test to assert
    public String getFirstCourseTitle() {
        wait.until(ExpectedConditions.visibilityOfAllElements(courseCards));
        return courseCards.get(0).findElement(By.tagName("h3")).getText();
    }
}