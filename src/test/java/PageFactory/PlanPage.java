package PageFactory;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.InputEvent;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import Config.Screenshot;
import driverSetup.BaseSteps;

public class PlanPage extends BaseSteps {
	Screenshot ss;
	@FindBy(xpath = "//p[text()='More']")
	WebElement more;
	@FindBy(xpath = "//p[@class=\"body-md flex group-[.list-lg]:body-lg text-primary\" and text()='Group Booking']")
	WebElement plan;	
	@FindBy(xpath = "//input[@placeholder=\"Email Address\"]")
	WebElement email;
	@FindBy(xpath = "//input[@type=\"tel\"]")
	WebElement phone;
	@FindBy (xpath = "//input[@name=\"travelDate\"]")
	WebElement date;
	@FindBy (xpath = "//input[@name=\"origin\"]")
	WebElement origin;
	@FindBy(xpath = "//input[@name=\"destination\"]")
	WebElement des;
	@FindBy(xpath = "//input[@name=\"passengersNumber\"]")
	WebElement pas;
	@FindBy(xpath = "//button[@type=\"submit\"]")
	WebElement cli;

	JavascriptExecutor js;


	public PlanPage(WebDriver driver) {
		super(driver);
	    WebDriverWait wait;
       ((JavascriptExecutor) driver).executeScript("window.scrollBy(0, 500);");
       ss = new Screenshot(driver);
	}

	public void Plan_page() throws InterruptedException, AWTException {		
		Thread.sleep(7000);
        more.click();
		Thread.sleep(2000);
		plan.click();
		Thread.sleep(2000);
		Set<String> s=driver.getWindowHandles();
		List<String> windowsList=new ArrayList<>(s);
		driver.switchTo().window(windowsList.get(1));   
		email.sendKeys("krishvicky97@gmail.com");
		Thread.sleep(2000);
		phone.sendKeys("9629643157");
		Thread.sleep(2000);
		date.sendKeys("15102024");
		origin.sendKeys("New Delhi");
		des.sendKeys("Mumbai");
		pas.sendKeys("10");
		cli.click();
    // ss.captureScreenshot("error2");
     	Thread.sleep(2000);
		driver.switchTo().alert().dismiss();
		Thread.sleep(2000);
		driver.quit();
	}

}