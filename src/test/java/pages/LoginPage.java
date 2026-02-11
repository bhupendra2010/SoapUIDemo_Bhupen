package pages;

import net.serenitybdd.annotations.DefaultUrl;
import net.serenitybdd.annotations.Steps;
import net.serenitybdd.core.annotations.findby.FindBy;
import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.core.pages.WebElementFacade;
import org.junit.Assert;

@DefaultUrl("https://www.saucedemo.com/")
public class LoginPage extends PageObject {

    @FindBy(id = "user-name")
    private WebElementFacade username;
    @FindBy(id = "password")
    private WebElementFacade password;
    @FindBy(id = "login-button")
    private WebElementFacade login;

    public void baseUrl(){
        open();
    }

    public void loginDetails(String user,String pass){
        username.sendKeys(user);
        clickOn(username);
        password.sendKeys(pass);
        clickOn(password);
        clickOn(login);
        String title = getDriver().getTitle();
        Assert.assertEquals("Swag Labs",title);
    }
}
