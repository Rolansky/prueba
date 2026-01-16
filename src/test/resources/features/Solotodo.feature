Feature: Solotodo Product Search
  As a user
  I want to search for products on Solotodo
  So that I can find and compare products

  @solotodo  
  Scenario: User searches for a monitor on Solotodo
    Given User navigates to Solotodo main page
    When User searches for product "monitor"
    Then Product search results should be displayed
    When User clicks on the first "monitor" product in the search results
    And User finds the monitor "Viewsonic VX2429", clicks its image, and verifies the "Descripción" section is visible in product detail
