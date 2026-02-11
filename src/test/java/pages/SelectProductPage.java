package pages;

import net.serenitybdd.core.annotations.findby.FindBy;
import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.core.pages.WebElementFacade;
import org.openqa.selenium.By;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class SelectProductPage extends PageObject {
    @FindBy(css = "span[class='shopping_cart_badge']")
    private WebElementFacade ShoppingCart;

    @FindBy(css = "div[class$='inventory_item_price']")
    private List<WebElementFacade> products;


    public void addToCart(String productName)  {
        String nameToUse = productName.replace(" ", "-");
        getDriver().findElement(By.id(String.format("add-to-cart-sauce-labs-%s", nameToUse))).click();
    }
    public void itemsCountInCart(String numberOfItems) {
        String expected = ShoppingCart.getText();
        assertEquals(expected, numberOfItems);
    }
    public void selectHighestPrice(){
        double maxPrice = 0.0;
        WebElementFacade highestPriceElement = null;

        for (WebElementFacade priceMatch : products) {
            double price = Double.parseDouble(priceMatch.getText().replace("$", "").trim());

            if (price > maxPrice) {
                maxPrice = price;
                highestPriceElement = priceMatch;
            }
        }

        if (highestPriceElement != null) {
            WebElementFacade parentItem = highestPriceElement.then().findBy(By.xpath("./ancestor::div[@class='inventory_item']"));
            WebElementFacade addToCartButton = parentItem.then().findBy(By.tagName("button"));
            addToCartButton.click();
            System.out.println("Selected highest price item: $" + maxPrice);

        }
    }
}
