@UI

Feature: Saucedemo basket validation

  Background:
    Given User is on saucedomo homepage
    When  User login with username "standard_user" and password "secret_sauce"


  Scenario: Verify CartProducts
      When I add the "backpack" to my cart
      When I add the "bike light" to my cart
      Then My cart shows "2" items added

  Scenario: select highest price item and put it in cart
    And   User select highest price item from the list
    Then  User add selected highest price item in cart.

  Scenario: select lowest price item and put it in cart
    And   User select highest price item from the list
    Then  User add selected lowest price item in cart.

  Scenario: select second highest price item and put it in cart
    And   User select highest price item from the list
    Then  User add selected second highest price item in cart.


