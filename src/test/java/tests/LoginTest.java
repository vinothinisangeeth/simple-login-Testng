package tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;

public class LoginTest extends BaseTest  {
     
     @Test
     public void loginTest() {
    	 System.out.println(driver.getTitle());
    	 
    	 //Assertion

    	 driver.findElement(By.id("username")).sendKeys("student");
    	 driver.findElement(By.id("password")).sendKeys("Password123");
    	 driver.findElement(By.id("submit")).click();
    	 Assert.assertTrue(driver.getCurrentUrl().contains("logged-in-successfully"));
    	 System.out.println("Login successfully");
     }

	}


