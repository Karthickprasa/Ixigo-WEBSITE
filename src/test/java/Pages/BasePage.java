package Pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BasePage {
	public static WebDriver driver;
	public static ChromeOptions chromeOptions;
	public static EdgeOptions edgeOptions;
 
	public BasePage(WebDriver driver2) {
		// TODO Auto-generated constructor stub
	}

	public static WebDriver chromedriver() {
		WebDriverManager.chromedriver().setup();
		chromeOptions = new ChromeOptions();
		chromeOptions.addArguments("start-maximized");
		chromeOptions.addArguments("disable-notifications");
		chromeOptions.addArguments("disable-popup-blocking");
		chromeOptions.addArguments("deny-permission-prompts");
		chromeOptions.addArguments("incognito");
 
		driver = new ChromeDriver();
		driver.get("https://www.ixigo.com/");
     	driver.manage().window().maximize();
 
		return driver;
	}
 
	
	
	public static void teardown() {
		driver.quit();
	}
}