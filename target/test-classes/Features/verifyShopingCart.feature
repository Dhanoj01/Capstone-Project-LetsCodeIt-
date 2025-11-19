

Feature: Shopping Cart

 
  Scenario: Validate the Shopping Cart page
    When click on practise Dropdown and click e-commerce practise
    And click on shop now button
    And choose the product 
    And click on Add to Bag button
    And go to cart
    And checkout the item and take screenshot
    Then Shopping cart page is validated successfully
   


