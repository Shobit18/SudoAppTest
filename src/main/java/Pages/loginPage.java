package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.PageFactory;

import Base.basePage;
import java.util.*;

public class loginPage {
	
	 WebDriver driver;

	    public loginPage(WebDriver driver){

			this.driver = driver;
			PageFactory.initElements(driver, this);
		}
	
	public void loginToApp(String username, String password) throws Exception {
		Thread.sleep(2000);
		driver.findElement(By.id("user-name")).sendKeys(username);
		driver.findElement(By.id("password")).sendKeys(password);
		driver.findElement(By.id("login-button")).click();
	}
	
	public String getLoginErrorMessage() {
		return driver.findElement(By.id("errorMessage")).getText();
	}
	

	
}
