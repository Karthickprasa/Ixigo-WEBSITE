package Pages;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.InputEvent;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import Config.Screenshot;
import driverSetup.BaseSteps;



public class BusPage extends BaseSteps{
	Screenshot ss;
	
	
	
	@FindBy(xpath="//p[@class=\"body-md text-charcoal-800\" and text()=\"Offers\"]")
	WebElement offer;
	@FindBy(xpath="//p[@class=\"body-md\"and text()='IDFC FIRST Bank ']")
	WebElement bank;
	@FindBy(xpath="//a[text()='Bus Offers']")
	WebElement bus;
	@FindBy(xpath="//input[@placeholder=\"From Station\"]")
	WebElement from;
	@FindBy(xpath="//input[@placeholder=\"To Station\"]")
	WebElement to;
	@FindBy(xpath="//input[@placeholder='Onward Journey Date']  ")
	WebElement date;
    @FindBy(xpath="//button[text()='Search']") WebElement Search;	
  //  @FindBy(xpath="//label[@for=\"priceDrop\"]") WebElement cli;
    
    @FindBy(xpath="//button[text()='Show Seats']")
    WebElement seat;
    @FindBy(xpath="//a[@title=\"ixigo.com\"]")
    WebElement home;
    JavascriptExecutor js ;
    
    

	public BusPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		ss = new Screenshot(driver);
		//((JavascriptExecutor) driver).executeScript("window.scrollTo(0, 0);");

	}
	
	public void Bus_page() throws InterruptedException, AWTException {
		Thread.sleep(3000);
		offer.click();
	    Thread.sleep(2000);
		bank.click();
		bus.click();		
		from.click();
		Thread.sleep(2000);
		Robot robo= new Robot();
		Thread.sleep(2000);		
		robo.mouseMove(250, 450);
		robo.mousePress(InputEvent.BUTTON1_DOWN_MASK);
		robo.mouseRelease(InputEvent.BUTTON1_DOWN_MASK);
		to.click();
		Thread.sleep(2000);
		Robot robo1= new Robot();
		Thread.sleep(2000);
		robo1.mouseMove(450, 450);
		robo1.mousePress(InputEvent.BUTTON1_DOWN_MASK);
		robo1.mouseRelease(InputEvent.BUTTON1_DOWN_MASK);
		date.click();
		Robot rob = new Robot();
		Thread.sleep(2000);
		rob.mouseMove(905, 450);
		Thread.sleep(2000);
		robo1.mousePress(InputEvent.BUTTON1_DOWN_MASK);
		robo1.mouseRelease(InputEvent.BUTTON1_DOWN_MASK);
	    Thread.sleep(2000);
	    Search.click();
		Thread.sleep(5000);	
		seat.click();
		Thread.sleep(3000);
		((JavascriptExecutor) driver).executeScript("window.scrollTo(0, 0);");
//        Thread.sleep(2000);
		home.click();
		
	
	}
}
