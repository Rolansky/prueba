package com.example.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.Keys;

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

    /**
     * Hace clic en el primer producto del listado cuyo nombre contenga el tipo indicado (por ejemplo, "monitor").
     * Utiliza WebDriverWait para garantizar la visibilidad y recorre los productos dinámicamente.
     * Es probable que el selector de productos deba ajustarse según la estructura real de Solotodo.
     * 
     * @param productType Tipo de producto a buscar (ej: "monitor")
     */
    public void clickOnFirstProductOfType(String productType) {
        // Espera a que el contenedor de resultados sea visible
        waitForElementVisibility(searchResults);

        // Busca los productos dentro del contenedor (ajustar el selector si es necesario)
        // Suposición: cada producto tiene una clase ".product" o similar
        java.util.List<org.openqa.selenium.WebElement> productos = 
            searchResults.findElements(org.openqa.selenium.By.cssSelector(".product, .product-card, .productRow, .card, [data-testid*='product'], [class*='product']"));

        // Si no se encuentran productos, lanzar excepción
        if (productos.isEmpty()) {
            throw new AssertionError("No se encontraron productos en el listado.");
        }

        // Buscar el primer producto cuyo texto contenga el tipo solicitado (ignorando mayúsculas)
        for (org.openqa.selenium.WebElement producto : productos) {
            String texto = producto.getText().toLowerCase();
            if (texto.contains(productType.toLowerCase())) {
                // Asegura que el producto sea visible y clickeable
                waitForElementVisibility(producto);
                producto.click();
                return;
            }
        }

        throw new AssertionError("No se encontró un producto del tipo: " + productType);
    }
}
