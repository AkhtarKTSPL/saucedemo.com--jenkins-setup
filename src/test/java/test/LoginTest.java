package test;


import org.testng.Assert;
import org.testng.annotations.Test;

import driver.DriverFactory;
import page.LoginPage;


public class LoginTest extends BaseTest {
	
	 @Test
	    public void validLoginTest() {

	        LoginPage loginPage = new LoginPage();

	        loginPage.login(
	                "standard_user",
	                "secret_sauce"
	        );

	        String currentUrl =
	                DriverFactory.getDriver().getCurrentUrl();

	        Assert.assertTrue(
	                currentUrl.contains("inventory"),
	                "User was not redirected to inventory page"
	        );
	    }
	
	
	
	

	 

}
