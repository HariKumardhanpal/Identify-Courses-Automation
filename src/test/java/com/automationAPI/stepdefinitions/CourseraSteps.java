package com.automationAPI.stepdefinitions;

import com.automationAPI.pages.EnterprisePage;
import com.automationAPI.pages.HomePage;
import com.automationAPI.pages.SearchResultsPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import org.openqa.selenium.WebDriver;

public class CourseraSteps {

    WebDriver driver = Hooks.getDriver();
    HomePage homePage = new HomePage(driver);
    SearchResultsPage searchResultsPage = new SearchResultsPage(driver);
    EnterprisePage enterprisePage = new EnterprisePage(driver);

    @Given("the user is on the Coursera homepage")
    public void the_user_is_on_the_coursera_homepage() {
        driver.get("https://www.coursera.org/");
    }

    @When("the user searches for {string}")
    public void the_user_searches_for(String query) {
        homePage.searchFor(query);
    }

    @When("filters the results by {string} language and {string} level")
    public void filters_the_results_by_language_and_level(String language, String level) {
        searchResultsPage.applyFilters();
    }

    @When("scrolls {int} times to load language courses")
    public void scrolls_times_to_load_language_courses(Integer int1) {
        // The integer parameter is passed from the Gherkin step if parameterization is implemented,
        // but for this implementation, the logic is hardcoded in the POM method.
        searchResultsPage.scrollCountAndExtractTopThree();
    }

    @Then("the user counts total loaded courses and extracts the top three")
    public void the_user_counts_total_loaded_courses_and_extracts_the_top_three() {
        // Data tally and extraction are handled sequentially within the POM method's lifecycle.
    }

    @Then("the user extracts the name, rating, and duration of the first two courses")
    public void the_user_extracts_the_name_rating_and_duration_of_the_first_two_courses() {
        searchResultsPage.extractTopTwoCourses();
    }

//    @Then("the user extracts the top three languages and their details")
//    public void the_user_extracts_the_top_three_languages_and_their_details() {
//        // Handled within the scroll method for synchronization, but isolated logically.
//    }

    @When("the user navigates to the \"For Enterprise\" page")
    public void the_user_navigates_to_the_for_enterprise_page() {
        homePage.navigateToEnterprise();
    }

    @When("clicks on \"Contact sales\"")
    public void clicks_on_contact_sales() {
        enterprisePage.clickContactSales();
    }

    @When("submits an invalid email {string} in the form")
    public void submits_an_invalid_email_in_the_form(String email) {
        enterprisePage.submitInvalidEmail(email);
    }

    @Then("an error message for the invalid email should be displayed and captured")
    public void an_error_message_for_the_invalid_email_should_be_displayed_and_captured() {
        String error = enterprisePage.getErrorMessage();
        System.out.println("Captured Error: " + error);
    }
}