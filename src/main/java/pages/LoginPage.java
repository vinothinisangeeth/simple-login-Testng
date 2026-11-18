package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {

		private   WebDriver driver;
    
    //Locator
    private By username=By.id("username");
    private By password=By.id("password");
    private By loginButton=By.id("submit");
   
    
    //Constructor
    
    public LoginPage(WebDriver driver)
    {
    	this.driver=driver;
    }

    //Actions
    public void enterUsername(String user)
    {
    	driver.findElement(username).sendKeys(user);
    }
    public void enterPassword(String pass)
    {
    	driver.findElement(password).sendKeys(pass);
    }
    public void clickLogin()
    {
    	driver.findElement(loginButton).click();
    }
    public void login(String user,String pass) {
    	enterUsername(user);
    	enterPassword(pass);
    	clickLogin();
    }
    
    
    
	}


