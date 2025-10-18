package stepDefination;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.LoginPage;
import pages.SelectProductPage;

public class SaucedemoCartSteps {
    LoginPage loginPage;
    SelectProductPage selectProductPage;

    @Given("User is on saucedomo homepage")
    public void user_is_on_saucedomo_homepage() {
        loginPage.baseUrl();

    }
    @When("User login with username {string} and password {string}")
    public void user_login_with_username_and_password(String string, String string2) {
        loginPage.loginDetails(string,string2);
    }
    @When("User select highest price item from the list")
    public void user_select_highest_price_item_from_the_list() {

    }
    @Then("User add selected highest price item in cart.")
    public void user_add_selected_highest_price_item_in_cart() {

        selectProductPage.selectHighestPrice();
    }

}
