package TestSteps;

import org.testng.Assert;
import org.testng.annotations.*;
import org.testng.annotations.Test;

import Base.basePage;
import Pages.loginPage;	
import Pages.*;

//import utils.BaseClass;

public class CartTest extends basePage {

    @Test

    public void cartValidation() throws Exception{

        setup();

        loginPage login =new loginPage(driver);

		login.loginToApp("standard_user", "secret_sauce");

//        login.clickLogin();

        InventoryPage inventory = new InventoryPage(driver);

        inventory.addProducts();

        inventory.openCart();

        CartPage cart =  new CartPage(driver);

        Assert.assertEquals(cart.getCartCount(),2);

        cart.removeProduct();

        Assert.assertEquals(cart.getCartCount(), 1);

        closeBrowser();
    }
}