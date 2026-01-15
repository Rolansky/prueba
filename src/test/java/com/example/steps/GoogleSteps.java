package com.example.steps;

import com.example.pages.GooglePage;
import com.example.pages.SolotodoPage;
import com.example.utils.DriverManager;
import io.cucumber.java.Before;
import io.cucumber.java.After;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import org.openqa.selenium.WebDriver;
import static org.junit.Assert.*;

public class GoogleSteps {
    private WebDriver driver;
    private GooglePage googlePage;
    private SolotodoPage solotodoPage;

    @Before
    public void setUp() {
        driver = DriverManager.initializeDriver("Chrome");
        googlePage = new GooglePage(driver);
        solotodoPage = new SolotodoPage(driver);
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

    // ===== Solotodo Steps =====
    @Given("User navigates to Solotodo main page")
    public void userNavigatesToSolotodo() {
        solotodoPage.navigateToSolotodo();
    }

    @When("User searches for product {string}")
    public void userSearchesForProduct(String productName) {
        solotodoPage.searchForProduct(productName);
    }

    @Then("Product search results should be displayed")
    public void productSearchResultsShouldBeDisplayed() {
        boolean resultsDisplayed = solotodoPage.areSearchResultsDisplayed();
        assertTrue("Product search results were not displayed", resultsDisplayed);
    }

    @Then("The search box should contain the searched product {string}")
    public void theSearchBoxShouldContainProduct(String productName) {
        String searchValue = solotodoPage.getSearchBoxValue();
        assertEquals("Search box does not contain the searched product", productName, searchValue);
    }

    @After
    public void tearDown() {
        DriverManager.quitDriver();
    }
}
