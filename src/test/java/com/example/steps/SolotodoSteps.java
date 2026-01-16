package com.example.steps;

import com.example.pages.SolotodoPage;
import io.cucumber.java.en.When;
import io.cucumber.java.en.And;
import org.openqa.selenium.WebDriver;
import com.example.utils.DriverManager;

/**
 * Step definitions para las acciones sobre la página de Solotodo.
 */
public class SolotodoSteps {

    private WebDriver driver = DriverManager.getDriver();
    private SolotodoPage solotodoPage = new SolotodoPage(driver);

    /**
     * Hace clic en el primer producto cuyo tipo coincida en el listado de resultados.
     * Usa selectores robustos para identificar los productos y asegura sincronización.
     * 
     * @param productType El tipo de producto a buscar (por ejemplo, "monitor").
     */
    @When("User clicks on the first {string} product in the search results")
    public void userClicksOnTheFirstProductInSearchResults(String productType) {
        solotodoPage.clickOnFirstProductOfType(productType);
    }

    /**
     * Busca el monitor "Viewsonic VX2429" por nombre exacto, hace clic en su imagen y valida la sección "Descripción".
     * Paso alineado con el modelo Page Object para máxima robustez y mantenibilidad.
     */
    @And("User finds the monitor \"Viewsonic VX2429\", clicks its image, and verifies the \"Descripción\" section is visible in product detail")
    public void userFindsMonitorAndVerifiesDescriptionSection() {
        solotodoPage.findAndClickProductImageByName("Viewsonic VX2429");
        solotodoPage.waitForDescriptionSection();
    }
}
