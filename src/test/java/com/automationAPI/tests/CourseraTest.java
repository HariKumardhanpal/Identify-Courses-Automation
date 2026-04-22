package com.automationAPI.tests;

import com.automationAPI.base.BaseTest;
import com.automationAPI.pages.HomePage;
import com.automationAPI.pages.SearchResultsPage;
import com.automationAPI.pages.EnterprisePage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CourseraTest extends BaseTest {

    @Test(priority = 1, description = "Search and filter Web Development courses")
    public void verifyWebDevCourses() {
        // We pass 'getDriver()' so the Page Object uses the thread-specific driver
        HomePage home = new HomePage(getDriver());
        SearchResultsPage results = new SearchResultsPage(getDriver());

        getDriver().get("https://www.coursera.org/");
        home.searchFor("Web Development");
        results.applyFilters();
        results.extractTopTwoCourses();

        // Validation (Corporate Requirement)
        Assert.assertTrue(getDriver().getTitle().contains("Online Courses"), "Title mismatch!");
    }

    @Test(priority = 2, description = "Validate Enterprise Email Error")
    public void verifyEnterpriseFormError() {
        HomePage home = new HomePage(getDriver());
        EnterprisePage enterprise = new EnterprisePage(getDriver());

        getDriver().get("https://www.coursera.org/");
        home.navigateToEnterprise();
        enterprise.clickContactSales();
        enterprise.submitInvalidEmail("perry");

        String errorMsg = enterprise.getErrorMessage();
        Assert.assertNotNull(errorMsg, "Error message was not displayed!");
    }

    @Test(priority = 3, description = "Scenario: Extract Language Learning Data")
    public void verifyLanguageLearningData() {
        HomePage home = new HomePage(getDriver());
        SearchResultsPage results = new SearchResultsPage(getDriver());

        // 1. Navigate
        getDriver().get("https://www.coursera.org/");

        // 2. Search for the specific keyword from your feature file
        home.searchFor("languages");

        // 3. Execute the complex scroll and extraction logic
        // Rationale: This is a heavy operation. By keeping it in its own @Test,
        // we can track its execution time independently.
        results.scrollCountAndExtractTopThree();

        // 4. Validation: Verify that courses were actually loaded
        int count = results.getTotalCourseCount();
        Assert.assertTrue(count > 0, "Failed to load any language courses after scrolling!");
    }
}


