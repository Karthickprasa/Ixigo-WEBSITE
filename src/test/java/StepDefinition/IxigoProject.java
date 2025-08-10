package StepDefinition;

import java.awt.AWTException;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import PageFactory.PlanPage;
import Pages.BasePage;
import Pages.BusPage;
import Pages.BusPage1;
import Pages.Flight;
import Pages.HotelPage;
import Pages.TrainPage;

public class IxigoProject {
	WebDriver driver;
	BusPage bus;
	TrainPage train;
	HotelPage hotel;
	PlanPage plan;
	BusPage1 Bus;
	Flight fli;
	
	@BeforeClass
	public void BasePagedriver() {
		 driver=BasePage.chromedriver();
	}
	
	/*
	 * Created By : Karthick Prasanna
	 * Reviewed By : Richa Singh
	 * The method presumably contains actions related to the bus page, such as navigating to the page, clicking buttons, or verifying elements.
	 */
  
  @Test (priority=3)
  public void click() throws InterruptedException, AWTException {
     bus = new BusPage(driver);
     bus.Bus_page();

  }
  /*
	 * Created By : 
	 * Reviewed By : Richa Singh
	 * The method presumably handles actions related to the bus page, such as navigating to that page, clicking buttons, or verifying certain elements.
	 */
  @Test (priority=2)
  
  public void bus() throws InterruptedException, AWTException {
	  Bus= new BusPage1(driver);
	  Bus.Bus1_page();
  }
  /*
	 * Created By : Karthick Prasanna
	 * Reviewed By : Richa Singh
	 * The method likely contains actions related to the train page, such as navigating to the page, performing clicks, or verifying the presence of elements
	 */
  
  @Test (priority=4)
  public void train() throws InterruptedException, AWTException {
	 train = new TrainPage(driver);
	 train.train_Page();
	 
  }
  /*
	 * Created By : Karthick Prasanna
	 * Reviewed By : Richa Singh
	 * The method is presumably responsible for performing actions related to the hotel page, such as navigating to that page, clicking buttons, or verifying certain elements.
	 */
  
  @Test (priority=5)
  public void hotel() throws InterruptedException, AWTException {
	  hotel=new HotelPage(driver);
	  hotel.hotel_page();
	  
  }
  /*
	 * Created By : Karthick Prasanna
	 * Reviewed By : Richa Singh
	 * The method navigates through user options checks whether it is working or not and logs out of the application.
	 */
 @Test(priority=6)
  public void PlanPage() throws InterruptedException, AWTException {
	  plan =new PlanPage(driver);
	  plan.Plan_page();
  }
 /*
	 * Created By : Karthick Prasanna
	 * Reviewed By : Richa Singh
	 * The method is presumably responsible for performing actions related to the flight page, such as navigating to the page, interacting with elements, or verifying conditions.
	 */
 @Test(priority=1)
  public void flight() throws InterruptedException, AWTException {
	 fli= new Flight(driver);
	 fli.flight_page1();
 }
  
  
}
