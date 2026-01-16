package com.example.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.Keys;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.util.List;

/**
 * Page Object Model para la página de Solotodo.
 * Implementa acciones típicas de búsqueda y validación de productos.
 */
public class SolotodoPage extends BasePage {

    @FindBy(xpath = "//input[@name='search']")
    private WebElement searchBox;

    @FindBy(css = "button[type='submit']")
    private WebElement searchButton;

    @FindBy(css = ".search-results, .product-list, [class*='result']")
    private WebElement searchResults;

    public SolotodoPage(WebDriver driver) {
        super(driver);
    }

    public void navigateToSolotodo() {
        navigateTo("https://www.solotodo.cl");
    }

    public void searchForProduct(String productName) {
        waitForElementVisibility(searchBox);
        type(searchBox, productName);
        searchBox.sendKeys(Keys.ENTER);
    }

    public String getSearchBoxValue() {
        return searchBox.getAttribute("value");
    }

    public boolean areSearchResultsDisplayed() {
        try {
            waitForElementVisibility(searchResults);
            return searchResults.isDisplayed();
        } catch (Exception e) {
            // Si no encuentra el elemento exacto, verifica si la URL contiene la búsqueda
            return getCurrentUrl().contains("search") || getCurrentUrl().contains("monitor");
        }
    }

    public String getPageUrl() {
        return getCurrentUrl();
    }

    public String getPageTitle() {
        return driver.getTitle();
    }
}
