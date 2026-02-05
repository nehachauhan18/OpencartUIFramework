package com.qa.opencart.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.qa.opencart.base.BaseTest;

public class LoginPageTest extends BaseTest{
	
@Test
public void loginPageUrlTest()
{
	String actualLoginPageUrl = lp.getLoginPageUrl();
	Assert.assertTrue(actualLoginPageUrl.contains("route=account/login"), "Invalid URL");
	
}
@Test
public void loginPageTitleTest()
{
	String actualLoginPageTitle = lp.getLoginPageTitle();
	Assert.assertEquals(actualLoginPageTitle, "Account Login");
}
@Test
public void forgotPwdIsDisplayedTest()
{
	Assert.assertTrue(lp.isForgotPwdDisplayed());
}

}
