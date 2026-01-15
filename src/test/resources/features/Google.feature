Feature: Google Search Functionality
  As a user
  I want to search on Google
  So that I can find information

  Scenario: User performs a basic search on Google
    Given User navigates to Google
    When User searches for "Selenium WebDriver"
    Then Search results should be displayed
    And The search box should contain "Selenium WebDriver"

  Scenario: User searches for another term
    Given User navigates to Google
    When User searches for "Cucumber BDD"
    Then Search results should be displayed
