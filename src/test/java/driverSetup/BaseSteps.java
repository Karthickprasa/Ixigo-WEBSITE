package driverSetup;



import java.time.Duration;
 
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
 
public class BaseSteps {
	protected WebDriver driver;
	protected WebDriverWait wait;
	
	public BaseSteps(WebDriver driver) {
		PageFactory.initElements(driver,this);
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		this.driver=driver;
	}
	public void waitElementToClickable(WebElement element) {
		wait.until(ExpectedConditions.elementToBeClickable(element));
	}
	public static WebDriver chromedriver() {
		// TODO Auto-generated method stub
		return null;
	}
	
}
 