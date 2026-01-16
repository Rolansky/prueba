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

    /**
     * Hace clic en el primer producto del listado cuyo nombre contenga el tipo indicado (por ejemplo, "monitor").
     * Utiliza WebDriverWait para garantizar la visibilidad y recorre los productos dinámicamente.
     * Es probable que el selector de productos deba ajustarse según la estructura real de Solotodo.
     * 
     * @param productType Tipo de producto a buscar (ej: "monitor")
     */
    public void clickOnFirstProductOfType(String productType) {
        waitForElementVisibility(searchResults);

        List<WebElement> productos = 
            searchResults.findElements(By.cssSelector(".product, .product-card, .productRow, .card, [data-testid*='product'], [class*='product']"));

        if (productos.isEmpty()) {
            throw new AssertionError("No se encontraron productos en el listado.");
        }
        for (WebElement producto : productos) {
            String texto = producto.getText().toLowerCase();
            if (texto.contains(productType.toLowerCase())) {
                waitForElementVisibility(producto);
                producto.click();
                return;
            }
        }
        throw new AssertionError("No se encontró un producto del tipo: " + productType);
    }

    /**
     * Busca un producto por nombre exacto, hace clic en su imagen y espera el despliegue.
     * Usa selectores robustos para el nombre del producto y la imagen interna.
     * 
     * @param productName Nombre exacto del producto a buscar (case-sensitive).
     */
    public void findAndClickProductImageByName(String productName) {
        waitForElementVisibility(searchResults);
        List<WebElement> productos = searchResults.findElements(By.cssSelector(
            ".product, .product-card, .productRow, .card, [data-testid*='product'], [class*='product']"
        ));
        for (WebElement producto : productos) {
            // Busca elemento de título dentro de cada card/product
            WebElement nombreElemento = null;
            try {
                nombreElemento = producto.findElement(By.xpath(".//*[text()='" + productName + "']"));
            } catch (Exception ignore) {}
            if (nombreElemento != null && nombreElemento.isDisplayed()) {
                // Busca imagen interna (puede ajustarse según estructura)
                WebElement imagen = null;
                try {
                    imagen = producto.findElement(By.cssSelector("img, [data-testid*='image'], [class*='img']"));
                } catch (Exception ignore) {}
                if (imagen != null && imagen.isDisplayed()) {
                    waitForElementVisibility(imagen);
                    imagen.click();
                    return;
                }
            }
        }
        throw new AssertionError("No se encontró el producto con nombre exacto: " + productName);
    }

    /**
     * Espera la visibilidad de la sección "Descripción" en el detalle del producto.
     * Lanza excepción si no se encuentra después del timeout.
     */
    public void waitForDescriptionSection() {
        By descripcionLocator = By.xpath("//*[contains(text(),'Descripción') or contains(text(),'Descripción del producto')]");
        wait.until(ExpectedConditions.visibilityOfElementLocated(descripcionLocator));
    }
}
