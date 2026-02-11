package stepDefination;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.annotations.Steps;
import pages.LoginPage;
import pages.ProductZtoAPage;
import pages.SelectProductPage;

public class SaucedemoCartSteps {
    LoginPage loginPage;
    SelectProductPage selectProductPage;
    ProductZtoAPage productZtoAPage;

    @Given("User is on saucedomo homepage")
    public void user_is_on_saucedomo_homepage() {
        loginPage.baseUrl();

    }
    @When("User login with username {string} and password {string}")
    public void user_login_with_username_and_password(String string, String string2) {
        loginPage.loginDetails(string,string2);
    }
    @When("User select highest price item from the list")
    public void user_select_highest_price_item_from_the_list() throws InterruptedException {
        productZtoAPage.selectdropdown();


    }
    @Then("User add selected highest price item in cart.")
    public void user_add_selected_highest_price_item_in_cart()  {

        //selectProductPage.selectHighestPrice();
        //productZtoAPage.selectparticularProduct();
        //productZtoAPage.selectMinimumPriceProduct();
        productZtoAPage.selectSecondHighestPrice();
    }

    @Then("User add selected lowest price item in cart.")
    public void userAddSelectedLowestPriceItemInCart() {
        productZtoAPage.selectMinimumPriceProduct();
    }

    @Then("User add selected second highest price item in cart.")
    public void userAddSelectedSecondHighestPriceItemInCart() {
        selectProductPage.selectHighestPrice();
    }

    @When("I add the {string} to my cart")
    public void iAddTheToMyCart(String arg0)  {
        selectProductPage.addToCart(arg0);
    }

    @Then("My cart shows {string} items added")
    public void myCartShowsItemsAdded(String arg0) {
        selectProductPage.itemsCountInCart(arg0);
    }
}
