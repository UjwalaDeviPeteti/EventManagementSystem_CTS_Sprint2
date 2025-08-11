package stepDefinitions;

import static org.junit.Assert.assertEquals;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;

import Base.BaseClass;
import PageObjects.BookingPage;
import PageObjects.HomePage;
import Reusable.ReusableFunctions;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class BookingSteps {

    WebDriver driver;
    HomePage hp;
    BookingPage bp;
    ReusableFunctions re;
    
   
    private static final Logger logger = LogManager.getLogger(BaseClass.class);

   
    @Given("User is on the Booking Page")
    public void user_is_on_booking_page() throws InterruptedException {
//        driver = Hooks.getDriver(); // ✅ Make sure WebDriver is initialized via Hooks
    	driver=BaseClass.driver;
        re = new ReusableFunctions(driver);
        hp = new HomePage(driver);
   	    bp = new BookingPage(driver);
        logger.info("Navigating to Booking Page...");
        Thread.sleep(3000);  // Optional: Replace with WebDriverWait
        hp.clickBooking();
    }

    @When("User clicks on the Book Now button")
    public void user_clicks_on_book_now_button() throws InterruptedException {
        logger.info("Clicked on Book Now without filling form");
//        bp = new BookingPage(driver);
        bp.clickBookNow();
    }

    @Then("User should see validation messages for all required fields")
    public void user_should_see_validation_messages() {
        logger.info("Checking validation error messages for blank submission");
        assertEquals("Your first name is required", bp.getFirstNameError());
        assertEquals("Your last name is required", bp.getLastNameError());
        assertEquals("Your phone number is required", bp.getPhoneError());
        assertEquals("Your email id is required", bp.getEmailError());
        assertEquals("Your event type is required", bp.getEventTypeError());
        assertEquals("Your event date is required", bp.getEventDateError());
        assertEquals("Your event time is required", bp.getEventTimeError());
        assertEquals("Your guest count is required", bp.getGuestCountError());
        assertEquals("Your catering option is required", bp.getCateringError());
        assertEquals("Your address is required", bp.getAddressError());
        assertEquals("Your city is required", bp.getCityError());
        assertEquals("Your pincode is required", bp.getPincodeError());
    }
    
    @Given("The User is on the Booking Page")
    public void the_user_is_on_booking_page() throws InterruptedException {
//        driver = Hooks.getDriver(); // ✅ Make sure WebDriver is initialized via Hooks
    	driver=BaseClass.driver;
        re = new ReusableFunctions(driver);
        hp = new HomePage(driver);
        bp = new BookingPage(driver);
        logger.info("Navigating to Booking Page...");
        Thread.sleep(3000);  // Optional: Replace with WebDriverWait
        hp.clickBooking();
    }

    @When("fills the booking form with the following detail")
    public void fills_the_booking_form_with_following_detail() throws IOException {
    	 logger.info("Filling booking form with provided data");
    	 File f=new File("src/test/resources/Configuration/config1.properties");
    	 FileInputStream fis=new FileInputStream(f);
    	 Properties data=new Properties();
    	 data.load(fis);
    	 bp.enterFirstName(data.getProperty("FirstName"));
       bp.enterLastName(data.getProperty("LastName"));
       bp.enterEmail(data.getProperty("EmailId"));
       bp.enterPhoneNumber(data.getProperty("PhoneNo"));
       bp.selectEventType(data.getProperty("EventType"));
       bp.enterEventDate(data.getProperty("EventDate"));
       bp.enterEventTime(data.getProperty("EventTime"));
       bp.enterGuestCount(data.getProperty("GuestCount"));
       bp.selectCateringService(data.getProperty("CateringService"));
       bp.enterAddress(data.getProperty("Address"));
       bp.selectCity(data.getProperty("City"));
       bp.enterPincode(data.getProperty("Pincode"));
       bp.enterEventDetail(data.getProperty("EventDetails"));
    	 
    }
    
    @When("clicks on the Book Now button")
    public void clicks_on_book_now_button() throws InterruptedException {
        logger.info("Clicked on Book Now without filling form");
//        bp = new BookingPage(driver);
        bp.clickBookNow();
    }

    @Then("User should see an error message indicating an invalid email format")
    public void user_should_see_invalid_email_error() {
        logger.info("Verifying error for invalid email");
        assertEquals("Invalid email", bp.getEmailError());
    }

    
    @Given(" launching the Booking Page")
    public void launching_the_booking_page() throws InterruptedException {
//        driver = Hooks.getDriver(); // ✅ Make sure WebDriver is initialized via Hooks
    	driver=BaseClass.driver;
        re = new ReusableFunctions(driver);
        hp = new HomePage(driver);
        bp = new BookingPage(driver);
        logger.info("Navigating to Booking Page...");
        Thread.sleep(3000);  // Optional: Replace with WebDriverWait
        hp.clickBooking();
    }
    
    @When("  User fills the booking form with following details invalid phoneno")
    public void user_fills_the_booking_form_with_following_details_invalid_phoneno() throws IOException {
    	 logger.info("Filling booking form with provided data");
    	 File f=new File("src/test/resources/Configuration/config2.properties");
    	 FileInputStream fis=new FileInputStream(f);
    	 Properties data=new Properties();
    	 data.load(fis);
    	 bp.enterFirstName(data.getProperty("FirstName"));
       bp.enterLastName(data.getProperty("LastName"));
       bp.enterEmail(data.getProperty("EmailId"));
       bp.enterPhoneNumber(data.getProperty("PhoneNo"));
       bp.selectEventType(data.getProperty("EventType"));
       bp.enterEventDate(data.getProperty("EventDate"));
       bp.enterEventTime(data.getProperty("EventTime"));
       bp.enterGuestCount(data.getProperty("GuestCount"));
       bp.selectCateringService(data.getProperty("CateringService"));
       bp.enterAddress(data.getProperty("Address"));
       bp.selectCity(data.getProperty("City"));
       bp.enterPincode(data.getProperty("Pincode"));
       bp.enterEventDetail(data.getProperty("EventDetails"));
    	 
    }
    @When("   click on the Book Now button")
    public void click_on_the_book_now_button() throws InterruptedException {
        logger.info("Clicked on Book Now without filling form");
//        bp = new BookingPage(driver);
        bp.clickBookNow();
    }

    @Then("  User should see an error message indicating phone number must be numeric")
    public void user_should_see_an_error_message_indicating_phone_number_must_be_numeric() {
        logger.info("Verifying error for non-numeric phone number");
        assertEquals("Phone number must be numeric", bp.getPhoneError());
    }

    
    @Given("  User launches  the Booking Page")
    public void user_launches_the_booking_page() throws InterruptedException {
        // Write code here that turns the phrase above into concrete actions
    	driver=BaseClass.driver;
        re = new ReusableFunctions(driver);
        hp = new HomePage(driver);
        bp = new BookingPage(driver);
        logger.info("Navigating to Booking Page...");
        Thread.sleep(3000);  // Optional: Replace with WebDriverWait
        hp.clickBooking();
    }
    @When("  User fills the booking form with following valid data")
    public void user_fills_the_booking_form_with_following_valid_data() throws IOException {
        // Write code here that turns the phrase above into concrete actions
    	logger.info("Filling booking form with provided data");
   	 File f=new File("src/test/resources/Configuration/config3.properties");
   	 FileInputStream fis=new FileInputStream(f);
   	 Properties data=new Properties();
   	 data.load(fis);
   	 bp.enterFirstName(data.getProperty("FirstName"));
      bp.enterLastName(data.getProperty("LastName"));
      bp.enterEmail(data.getProperty("EmailId"));
      bp.enterPhoneNumber(data.getProperty("PhoneNo"));
      bp.selectEventType(data.getProperty("EventType"));
      bp.enterEventDate(data.getProperty("EventDate"));
      bp.enterEventTime(data.getProperty("EventTime"));
      bp.enterGuestCount(data.getProperty("GuestCount"));
      bp.selectCateringService(data.getProperty("CateringService"));
      bp.enterAddress(data.getProperty("Address"));
      bp.selectCity(data.getProperty("City"));
      bp.enterPincode(data.getProperty("Pincode"));
      bp.enterEventDetail(data.getProperty("EventDetails"));
    }
    @When("  clicks on the BookNow button")
    public void clicks_on_the_book_now_button() throws InterruptedException {
        // Write code here that turns the phrase above into concrete actions
    	 logger.info("Clicked on Book Now without filling form");
//       bp = new BookingPage(driver);
         bp.clickBookNow();
    }
    @Then("  User should see a confirmation message")
    public void user_should_see_a_confirmation_message() throws InterruptedException {
        // Write code here that turns the phrase above into concrete actions
    	logger.info("Verifying booking confirmation message");
        assertEquals("Your Booking has been Confirmed !", bp.getConfirmationMessage());

    	
    }
    @Then("User should see a confirmation message")
    public void user_should_see_confirmation_message() {
        logger.info("Verifying booking confirmation message");
        assertEquals("Your Booking has been Confirmed !", bp.getConfirmationMessage());
    }
}
