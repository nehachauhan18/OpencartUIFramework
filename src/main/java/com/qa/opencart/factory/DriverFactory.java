package com.qa.opencart.factory;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import com.qa.opencart.exceptions.FrameworkException;

public class DriverFactory {
	WebDriver driver;
	String URL = "https://www.naveenautomationlabs.com/opencart/index.php?route=account/login";

	public WebDriver initBrowser(String browserName)
	{
		System.out.println("browser name entered: " +browserName);
		
		switch (browserName.toLowerCase().trim()) {
		case "chrome":
			
		driver = new ChromeDriver();
			break;
			
		case "edge":
		driver = new EdgeDriver();
		    break;
		
		case "firefox":
			driver = new FirefoxDriver();
			break;
			
		default:
			System.out.println("Please enter the correct browser name");
			throw new FrameworkException("Invalid Browser");
			
		}
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get(URL);
		return driver;
		
	}

}
