package pages;

import ch.qos.logback.core.joran.sanity.Pair;
import net.serenitybdd.core.annotations.findby.FindBy;
import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.core.pages.WebElementFacade;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.Select;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ProductZtoAPage extends PageObject {
   @FindBy(xpath = "//select[@class='product_sort_container']")
   private WebElementFacade dropdown;

   @FindBy(xpath = "//button[@id='add-to-cart-sauce-labs-bike-light']")
   private  WebElementFacade Bikelight;

   @FindBy(css = "div[data-test$='inventory-item-price']")
   private List<WebElementFacade> Products;

   @FindBy(xpath = "//a[@class='shopping_cart_link']")
   private   WebElementFacade CartLink;

   public void selectdropdown(){
    Select select=new Select(dropdown);
    select.selectByIndex(2);

    }
    public void selectparticularProduct()  {
        Bikelight.click();
        System.out.println("Selected particular Product");

    }
    public void selectMinimumPriceProduct(){
    double price=Double.MAX_VALUE;
    WebElementFacade minprice=null;
    for(WebElementFacade picematch:Products){
        double currentPrice = Double.parseDouble(picematch.getText().replace("$","").trim());
        if(currentPrice  < price){
            price =currentPrice ;
            minprice=picematch;
        }
    }
        if (minprice != null) {
            WebElementFacade parentItem = minprice.findBy(By.xpath("./ancestor::div[@class='inventory_item']"));
            WebElementFacade addToCartButton = parentItem.findBy(By.tagName("button"));
            addToCartButton.click();
            System.out.println("Selected lowest price item: $" + price);
            //Assert.assertNotNull(price);
            //Assert.assertEquals(7.99,price);
            Assert.assertNotNull("Minimum price product was not found", minprice);

        }
        else {
            System.out.println("No products found!");
        }
        CartLink.click();
    }
    public void selectSecondHighestPrice() {

        Map<WebElementFacade, Double> priceMap =new HashMap<>();
        for(WebElementFacade priceMatch :Products){
            double price =Double.parseDouble(priceMatch.getText().replace("$","").trim());
            priceMap.put(priceMatch,price);
        }
        List<Map.Entry<WebElementFacade,Double>> sortedList =new ArrayList<>(priceMap.entrySet());
        sortedList.sort((a , b) -> Double.compare(b.getValue(),a.getValue()));

        if(sortedList.size() <2){
            System.out.println("Not Enough products to select the second highest price.");
            return;
        }
        Map.Entry<WebElementFacade , Double> secondHighest = sortedList.get(1);
        WebElementFacade parentItem = secondHighest.getKey().then().findBy(By.xpath("./ancestor::div[@class='inventory_item']"));
        WebElementFacade addToCartButton = parentItem.then().findBy(By.tagName("button"));
        addToCartButton.click();
        System.out.println("Selected second highest price item: $" +secondHighest.getValue());


    }

}
