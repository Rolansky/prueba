package com.example.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class GooglePage extends BasePage {

    @FindBy(name = "q")
    private WebElement searchBox;

    @FindBy(name = "btnK")
    private WebElement searchButton;

    public GooglePage(WebDriver driver) {
        super(driver);
    }

    public void navigateToGoogle() {
        navigateTo("https://www.google.com");
    }

    public void searchFor(String searchTerm) {
        type(searchBox, searchTerm);
        click(searchButton);
    }

    public String getSearchBoxValue() {
        return searchBox.getAttribute("value");
    }

    public String getPageUrl() {
        return getCurrentUrl();
    }
}
