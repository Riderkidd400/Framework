package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Login {
	
	@FindBy(id="user-name")WebElement username;
	@FindBy(name="password")WebElement password;
	@FindBy(id="login-button")WebElement loginbutton;
	
	
	public Login(WebDriver driver) {
		
		PageFactory.initElements(driver, this);
		
	}
	
	//action

	public void logintoApp(String uname , String Pword) {
		
		username.sendKeys(uname);
		password.sendKeys(Pword);
		loginbutton.click();
		
	}
	

}


