package Pages;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.InputEvent;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.devtools.v127.page.model.Screenshot;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import driverSetup.BaseSteps;

public class HotelPage extends BaseSteps{
	Screenshot ss;

	
	  @FindBy(xpath="//p[@class=\"body-md text-charcoal-800\"and text()='Offers']")
      WebElement find;
	  @FindBy(xpath="//a[@class=\"px-15 py-2 lg:border lg:rounded-20 lg:border-secondary\" and text()='Hotels']")
	  WebElement hotel;
	  @FindBy(xpath="//p[@class=\"body-md\" and text()='MobiKwik']")
	  WebElement mobi;
	  @FindBy(xpath="//p[@class='body-sm text-brand-600']")
	  WebElement det;
	  @FindBy(xpath="//button[text()='Search Hotels']")
	  WebElement sear;
	 
//	  @FindBy(xpath="//button[text()='Search Hotels']")
//	  WebElement sear;
	  @FindBy(xpath="//p[text()='Destination']")
	  WebElement des; //Hotel
	  @FindBy(xpath="//p[text()='Check-in']")
	  WebElement des1;
//	  @FindBy(xpath="//p[text()='Check-out']")
//	  WebElement des2;
//	  @FindBy(xpath="//button[@data-testid=\"search-hotels\"]")
//	  WebElement des3;
	  @FindBy(xpath = "//div[text()='Search']")
	  WebElement clic;
	  @FindBy(xpath="//img[@alt='ixigo.com']")
	  WebElement home;
	  
	  public HotelPage (WebDriver driver) {
		  
     	 super(driver);

     	
      }  
	  public void hotel_page() throws InterruptedException, AWTException {
		  Thread.sleep(2000);
		  find.click();
		  Thread.sleep(2000);
		  hotel.click();
		  Thread.sleep(2000);
		  mobi.click();
		  Thread.sleep(2000);
		  det.click();
		  Thread.sleep(2000);
		  sear.click();
		  Thread.sleep(2000);
		  des.click();
		  Robot robo= new Robot();
		  Thread.sleep(2000);		
		  robo.mouseMove(250,650);
		  robo.mousePress(InputEvent.BUTTON1_DOWN_MASK);
		  robo.mouseRelease(InputEvent.BUTTON1_DOWN_MASK);
//		  Thread.sleep(2000);
		  des1.click();
		  Robot robo1= new Robot();
		  Thread.sleep(2000);		
		  robo1.mouseMove(650, 650);
		  robo1.mousePress(InputEvent.BUTTON1_DOWN_MASK);
		  robo1.mouseRelease(InputEvent.BUTTON1_DOWN_MASK);
		  Thread.sleep(2000);
		  clic.click();
		  Thread.sleep(2000);
		  home.click();
		  Thread.sleep(4000);
        
		
	  }
}
