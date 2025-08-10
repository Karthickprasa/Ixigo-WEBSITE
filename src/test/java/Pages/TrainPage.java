package Pages;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.InputEvent;
import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import driverSetup.BaseSteps;

public class TrainPage extends BaseSteps {


       @FindBy(xpath="//p[@class=\"body-md text-charcoal-800\"and text()='Offers']")
          WebElement find;
        @FindBy(xpath="//a[text()='Trains']")
        WebElement train;
        @FindBy(xpath="//p[text()='UPI']")
        WebElement upi;
        @FindBy(xpath="//h2[@class=\"body-lg lg:mt-10 font-semibold\" and text()='Pay ₹0 Payment Gateway Charges On Train Bookings']")
        WebElement tra;  //train clicking
        @FindBy(xpath="//button[text()='Search Trains']")
        WebElement search;
        @FindBy(xpath="//a[div/div[text()='Vande Bharat'] and div/div[text()='Express']]")
        WebElement tra1;
        
        @FindBy(xpath="//div[@class=\"input-label\" and text()='From']")
        WebElement tra2;
        @FindBy (xpath = "//input[@placeholder='Leaving from']")
        WebElement tra9;
        @FindBy(xpath="//div[@class=\"input-label\" and text()='To']")
        WebElement tra3;
        @FindBy(xpath = "//input[@placeholder='Going to']")
        WebElement tra10;
        @FindBy(xpath="//div[@class=\"input-label\" and text()='Departure Date']")
        WebElement tra4;
        @FindBy(xpath="//div[@class=\"u-ripple\"]")
        WebElement tra5;
        @FindBy(xpath="//div[@class=\"date-tile u-ib \"and text()='Thu, 17 Oct']")
        WebElement tra6;
        @FindBy(xpath="(//button[@class=\"c-btn u-link enabled\" and text()='Show Availability'][1])")
        WebElement tra7;
//       @FindBy(xpath="(//div[@class=\"book-btn\"][1])")
//        WebElement tra8;
        @FindBy(xpath="//img[@class='ixigo-logo']")
  	  WebElement home;
  	
        

         public TrainPage (WebDriver driver) {
        	 super(driver);

        	
         }
         public void train_Page() throws InterruptedException,AWTException {
      	   Thread.sleep(2000);
      	   find.click();	  
	   Thread.sleep(2000);
       train.click();
       Thread.sleep(2000);
       upi.click();
       Thread.sleep(2000);
       train.click();
       Robot robo1= new Robot();
		Thread.sleep(2000);
		robo1.mouseMove(450, 450);
		robo1.mousePress(InputEvent.BUTTON1_DOWN_MASK);
		robo1.mouseRelease(InputEvent.BUTTON1_DOWN_MASK);
		Thread.sleep(2000);
		search.click();
		Thread.sleep(2000);
		tra1.click();
		Thread.sleep(2000);
		tra2.click();
		tra9.sendKeys("Mumbai");
		Robot robo= new Robot();
		Thread.sleep(2000);
		robo.mouseMove(250, 450);
		robo.mousePress(InputEvent.BUTTON1_DOWN_MASK);
		robo.mouseRelease(InputEvent.BUTTON1_DOWN_MASK);
		Thread.sleep(2000);
		Thread.sleep(2000);
		tra3.click();
		Thread.sleep(2000);
		tra10.sendKeys("Chennai");
		Robot robo11= new Robot();
		Thread.sleep(2000);
		robo11.mouseMove(650, 450);
		robo11.mousePress(InputEvent.BUTTON1_DOWN_MASK);
		robo11.mouseRelease(InputEvent.BUTTON1_DOWN_MASK);
		Thread.sleep(2000);
		tra4.click();
		Robot robo111= new Robot();
		Thread.sleep(2000);
		robo111.mouseMove(900, 650);
		robo111.mousePress(InputEvent.BUTTON1_DOWN_MASK);
		robo111.mouseRelease(InputEvent.BUTTON1_DOWN_MASK);
		Thread.sleep(2000);
		tra5.click();
		Thread.sleep(2000);
		tra6.click();
		Thread.sleep(2000);
		tra7.click();
		Robot robo1111= new Robot();
		Thread.sleep(2000);
		robo1111.mouseMove(900, 450);
		robo1111.mousePress(InputEvent.BUTTON1_DOWN_MASK);
		robo1111.mouseRelease(InputEvent.BUTTON1_DOWN_MASK);
		Thread.sleep(2000);
		
//	tra8.click();
//	driver.switchTo().frame(1);
//Thread.sleep(2000);
//	    Robot robo4= new Robot();
//		Thread.sleep(2000);
//		robo4.mouseMove(950, 650);
//		robo4.mousePress(InputEvent.BUTTON1_DOWN_MASK);
//		robo4.mouseRelease(InputEvent.BUTTON1_DOWN_MASK);
//	    Thread.sleep(2000);
	home.click();
	Thread.sleep(2000);
	
//	   WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5));
//	   Actions action = new Actions(driver);
//	   Thread.sleep(2000);
//	   wait.until(ExpectedConditions.visibilityOf(find));
//	   Thread.sleep(2000);
//	   action.moveToElement(find).click().build().perform();
	      }
         
        }
