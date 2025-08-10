package Report;

import java.awt.AWTException;
import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import PageFactory.PlanPage;
import Pages.BasePage;
import Pages.BusPage;
import Pages.BusPage1;
import Pages.Flight;
import Pages.HotelPage;
import Pages.TrainPage;
import driverSetup.BaseSteps;

public class ExtentReport {
	WebDriver driver;
//	FlightPage flight;
	BusPage bus;
	BusPage1 booking;
	HotelPage hotel;
	PlanPage plan;
	TrainPage train;
	Flight fli;
	
	private ExtentReports extent;
    private ExtentTest test;
    
    @BeforeClass
    public void beforeTest() throws AWTException {
    	ExtentSparkReporter htmlReporter = new ExtentSparkReporter("C:\\Users\\kthopper\\OneDrive - Capgemini\\Desktop\\extentReport.html");
    	extent = new ExtentReports();
        extent.attachReporter(htmlReporter);
        
        driver = BasePage.chromedriver();
        fli= new Flight(driver);
        bus= new BusPage(driver);
        booking= new BusPage1(driver);
        hotel= new HotelPage(driver);
        train= new TrainPage(driver);
        plan= new PlanPage(driver);

    }
    
  @Test(priority=1)
  public void FlightPage() throws InterruptedException, AWTException, IOException {
	  test= extent.createTest("Flight Page Test");
	  fli.flight_page1();
	  test.pass("Flight Page test executed successfully");
  }
 
  @Test(priority=3)  
  public void BusPage() throws InterruptedException, AWTException {
	  test=extent.createTest("Booking");
	  bus.Bus_page();
	  test.pass("Booking test executed successfully");
  }
  @Test  (priority=2)
  public void BusPage1() throws InterruptedException, AWTException {
	  test= extent.createTest("error");
	  booking.Bus1_page();
	  test.pass("invalid test executed successfully");
  }
  @Test(priority=4)
  public void TrianPage() throws InterruptedException, AWTException {
	  test=extent.createTest("train");
	  train.train_Page();
	  test.pass("Train test excuted successfully");
  }
  @Test(priority=5)
  public void HotelPage() throws InterruptedException, AWTException {
	  test = extent.createTest("hotel");
	  hotel.hotel_page();
	  test.pass("Hotel test executed successfully");
  }
 
	  @AfterClass
	    public void tearDown() {
	        if (driver != null) {
	            driver.quit();
	        }
	        extent.flush(); // Finalize the report
	    }
	}