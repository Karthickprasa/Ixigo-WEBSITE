package Pages;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.InputEvent;
import java.util.Set;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import Config.Screenshot;
import driverSetup.BaseSteps;

public class Flight extends BaseSteps {
	Screenshot ss;
	WebDriver driver;

	@FindBy(xpath="//p[@class=\"body-md text-charcoal-800\" and text()=\"Offers\"]")
	WebElement find1;
	@FindBy(xpath="//p[@class=\"body-md\"and text()='AU Bank']") WebElement bank;
	@FindBy(xpath="//a[contains(@class, 'px-15 py-2') and text()='Flights']") WebElement flight;
	@FindBy(xpath="//p[@class=\"body-md\"and text()='AU Bank']") WebElement Bank;
	@FindBy(xpath="//h2[@class=\"body-lg lg:mt-10 font-semibold\"and text()='Get Flat 10% Off on Flights via ixigo AU Credit Card']") WebElement text;
	@FindBy(xpath="//button[text()=\"Search Flights\"][1]") WebElement search;
	@FindBy(xpath = "//span[@class='absolute top-20' and text()='From']")
	WebElement from;
	@FindBy(xpath = "//span[@class='block truncate' and text()='Mumbai'][1]")
	WebElement mumbai;
	@FindBy(xpath = "//span[@class='absolute top-20' and text()='To']")
	WebElement fin;
	@FindBy (xpath = "//p[text()='Departure']")
	WebElement dep;
	@FindBy(xpath = "//button[text()='Search']")
	WebElement sear;
//	@FindBy(xpath = "//button[text()='Book'][1]")
//	WebElement book;
	  @FindBy(xpath="//img[@alt='ixigo.com']")
	  WebElement home;
    
	public Flight(WebDriver driver) {
		super(driver);
		ss = new Screenshot(driver);
	}
	
	public void flight_page1() throws InterruptedException, AWTException {
		Thread.sleep(2000);
		find1.click();
		Thread.sleep(2000);
		bank.click();
		Thread.sleep(2000);
		flight.click();
		Thread.sleep(2000);
		Bank.click();		
		Thread.sleep(2000);
		text.click();
		Thread.sleep(2000);
		search.click();
		Thread.sleep(2000);
		from.click();
		mumbai.click();
//		Thread.sleep(2000);
		fin.click();
		Robot robo1= new Robot();
		Thread.sleep(2000);		
		robo1.mouseMove(450, 450);
		robo1.mousePress(InputEvent.BUTTON1_DOWN_MASK);
		robo1.mouseRelease(InputEvent.BUTTON1_DOWN_MASK);
		dep.click();
		Robot robo11= new Robot();
		Thread.sleep(2000);		
		robo11.mouseMove(650, 650);
		robo11.mousePress(InputEvent.BUTTON1_DOWN_MASK);
		robo11.mouseRelease(InputEvent.BUTTON1_DOWN_MASK);
		Thread.sleep(1000);
		sear.click();
		Robot robo111= new Robot();
		Thread.sleep(2000);		
		robo111.mouseMove(850, 450);
		robo111.mousePress(InputEvent.BUTTON1_DOWN_MASK);
		robo111.mouseRelease(InputEvent.BUTTON1_DOWN_MASK);
		Thread.sleep(2000);
		Thread.sleep(2000);
		//.click();
		Thread.sleep(2000);
		home.click();

		
		
		
}
	}