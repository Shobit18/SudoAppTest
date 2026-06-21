package TestSteps;

import org.testng.Assert;
import org.testng.annotations.*;

import Base.basePage;
import Pages.loginPage;


public class loginPageTest extends basePage {

    loginPage login;

    @BeforeMethod
    public void start(){

        setup();

        login = new loginPage(driver);
    }

    @Test
    public void validLogin() throws Exception{

        login.loginToApp("standard_user", "secret_sauce");

        
    }

    @Test
    public void invalidLogin() throws Exception{

    	 login.loginToApp("standard_u", "secret_sauce");
    }

    @AfterMethod
    public void stop(){

        closeBrowser();
    }
}