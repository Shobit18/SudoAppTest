package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;

public class CartPage {

    WebDriver driver;

    public CartPage(WebDriver driver){

        this.driver = driver;
    }

//    By cartItems =
//    By.className("cart_item");
//
//    By removeBtn =
//    By.id("remove-sauce-labs-backpack");

    public Dimension getCartCount(){
//
//        return driver
//        .findElements(cartItems)
//        .size();
    	return driver.findElement(By.className("cart_item")).getSize();
    }

    public void removeProduct(){

//        driver.findElement(removeBtn)
//        .click();
    	driver.findElement(By.id("remove-sauce-labs-backpack")).click();
    }
}