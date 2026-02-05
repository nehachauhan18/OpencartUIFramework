package com.qa.opencart.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
	 private WebDriver driver;
	 private By email = By.id("input-email");
	 private By pwd = By.id("input-password");
	 private By forgotPwd = By.xpath("//div[@class='form-group']/a");
	 private By loginBtn = By.xpath("//input[@type=\"submit\"]");
	 
	
	public LoginPage(WebDriver driver)
	{
		this.driver = driver;
	}
	
	public String getLoginPageUrl()
	{
		String loginpageURL = driver.getCurrentUrl();
		System.out.println("Login page URL is: " +loginpageURL);
		return loginpageURL;
	}
	
	public String getLoginPageTitle()
	{
		String loginpageTitle = driver.getTitle();
		System.out.println("Login page URL is: " +loginpageTitle);
		return loginpageTitle;
	}
	
//	public void doLogin(String uname, String upwd)
//	{
//		System.out.println("Username Passed:" +uname);
//		System.out.println("Password Passed:" +upwd);
//		driver.findElement(email).sendKeys(uname);
//		driver.findElement(pwd).sendKeys(upwd);
//		driver.findElement(loginBtn).click();
//	}
  public boolean isForgotPwdDisplayed()
  {
	 return driver.findElement(forgotPwd).isDisplayed();
	 
  }
}
