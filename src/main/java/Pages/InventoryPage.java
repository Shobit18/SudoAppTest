package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class InventoryPage {

    WebDriver driver;

    public InventoryPage(WebDriver driver){

        this.driver = driver;
    }

//    By backpack =
//    By.id("add-to-cart-sauce-labs-backpack");
//
//    By tshirt =
//    By.id("add-to-cart-sauce-labs-bolt-t-shirt");
//
//    By cart =
//    By.className("shopping_cart_link");

    public void addProducts(){

//        driver.findElement(backpack)
//        .click();
//
//        driver.findElement(tshirt)
//        .click();
		driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();

		driver.findElement(By.id("add-to-cart-sauce-labs-bolt-t-shirt")).click();
    }

    public void openCart(){

//        driver.findElement(cart)
//        .click();
    	driver.findElement(By.className("shopping_cart_link")).click();
    }
}