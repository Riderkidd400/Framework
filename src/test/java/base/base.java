package base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;

public class base {
	
	private static base testbase;
	private static WebDriver driver;
	
	
	private base() {
		
		String Browser = "chrome";
		
		ChromeOptions options = new ChromeOptions();
		
		options.addArguments("--incognito");
		
		if(Browser.equalsIgnoreCase("chrome")) {
			
			driver = new ChromeDriver();
			
		}else if(Browser.equalsIgnoreCase("edge")) {
			
			driver = new EdgeDriver();
		}
		
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.manage().deleteAllCookies();
	
	}
	
	public static void InitiateDriver() {
		
		if(testbase == null)
		{
			
			testbase = new base();
			
		}
	}
	
	public static WebDriver getDriver() {
		
		return driver;
		
	}
	
	public static void OpenUrl(String Url) {
		
		driver.get(Url);
		
	}
	
	public static void teardown() {
		
		
		if(driver != null) {
			
			driver.close();
			
			driver.quit();
			
		}
		
		testbase = null ;
	}
	

	
}
