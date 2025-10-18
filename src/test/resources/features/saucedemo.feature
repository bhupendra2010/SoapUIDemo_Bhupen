@UI

Feature: Saucedemo basket validation

Scenario: select highest price item and put it in cart
  Given User is on saucedomo homepage
  When  User login with username "standard_user" and password "secret_sauce"
  And   User select highest price item from the list
  Then  User add selected highest price item in cart.


