package com.example.steps;

import com.example.pages.SolotodoPage;
import com.example.utils.DriverManager;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import org.openqa.selenium.WebDriver;
import static org.junit.Assert.*;

/**
 * Step definitions para las acciones sobre la página de Solotodo.
 */
public class SolotodoSteps {

    private WebDriver driver = DriverManager.getDriver();
    private SolotodoPage solotodoPage = new SolotodoPage(driver);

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
}
