package com.example.steps;

import com.example.pages.GooglePage;
import com.example.utils.DriverManager;
import io.cucumber.java.Before;
import io.cucumber.java.After;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import org.openqa.selenium.WebDriver;
import static org.junit.Assert.*;

/**
 * Step definitions para las acciones sobre la página de Google.
 */
public class GoogleSteps {
    private WebDriver driver;
    private GooglePage googlePage;

    @Before
    public void setUp() {
        driver = DriverManager.initializeDriver("Chrome");
        googlePage = new GooglePage(driver);
    }

    // ===== Google Steps =====
    @Given("User navigates to Google")
    public void userNavigatesToGoogle() {
        googlePage.navigateToGoogle();
    }

    @When("User searches for {string}")
    public void userSearchesFor(String searchTerm) {
        googlePage.searchFor(searchTerm);
    }

    @Then("Search results should be displayed")
    public void searchResultsShouldBeDisplayed() {
        String url = googlePage.getPageUrl();
        assertTrue("Search was not performed", url.contains("q="));
    }

    @Then("The search box should contain {string}")
    public void theSearchBoxShouldContain(String expectedText) {
        String searchValue = googlePage.getSearchBoxValue();
        assertEquals("Search box does not contain expected text", expectedText, searchValue);
    }

    @After
    public void tearDown() {
        DriverManager.quitDriver();
    }
}
