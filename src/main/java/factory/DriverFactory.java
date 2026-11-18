package factory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import utilities.ConfigReader;

public class DriverFactory {
	private static WebDriver driver;
	
	public static WebDriver initDriver()
	{
		String browser=ConfigReader.get("browser");
		if(browser.equalsIgnoreCase("chrome")) {
			driver=new ChromeDriver();
		}else if(browser.equalsIgnoreCase("firefox"))
		{
			driver=new FirefoxDriver();
		}else
		{
			throw new RuntimeException("Unsupported browser"+browser);
		}
		driver.manage().window().maximize();
		return driver;
		
	}
	public static WebDriver getDriver() {
		return driver;
		
	}
	public static void quitDriver() {
		if(driver!=null)
		{
			driver.quit();
			driver=null;
		}
	}

}
