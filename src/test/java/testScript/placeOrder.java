package testScript;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import base.base;
import pages.Login;

public class placeOrder {
	
	WebDriver driver;
	Login loginpage;
	
	@BeforeTest
	public void setup() {
		
		base.InitiateDriver();
		driver = base.getDriver();
		base.OpenUrl("https://www.saucedemo.com/");
		loginpage = new Login(driver);
		
	}
	
  @Test
  public void validlogintest() {
	  
	  loginpage.logintoApp("standard_user", "secret_sauce");
	  
  }
  
  @AfterTest
  public void closebrowser() {
	  
	  base.teardown();
	  
  }
}
