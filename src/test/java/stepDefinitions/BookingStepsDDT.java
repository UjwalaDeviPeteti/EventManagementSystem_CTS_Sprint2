package stepDefinitions;

import static org.testng.Assert.assertEquals;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;

//import com.aventstack.extentreports.util.Assert;

import Base.BaseClass;
import PageObjects.BookingPage;
import PageObjects.HomePage;
import Reusable.ReusableFunctions;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import utilities.BookingData;

public class BookingStepsDDT {
	 WebDriver driver;
	    HomePage hp;
	    BookingPage bp;
	    ReusableFunctions re;
	    
	    Map<String, String> testData;

//	    String excelPath = "src/test/resources/testdata/EventBookings.xlsx"; // adjust this path
//	    String sheetName = "Sheet1";
	    
	   
	    private static final Logger logger = LogManager.getLogger(BaseClass.class);
	    
	    public void validateBookingOutcome(String rowIndex) {
	        int index = Integer.parseInt(rowIndex);
	        HashMap<String, String> data = BookingData.excelData.get(index - 1);
	        String exp_res = data.get("Result");  // Valid or Invalid

	        try {
	            boolean isConfirmationDisplayed = bp.isConfirmationMessageDisplayed();  // true if success message appears

	            if (exp_res.equalsIgnoreCase("Valid")) {
	                Assert.assertTrue("Expected confirmation, but none displayed", isConfirmationDisplayed);
	            } else if (exp_res.equalsIgnoreCase("Invalid")) {
	                Assert.assertFalse("Unexpected confirmation message for invalid input", isConfirmationDisplayed);
	            }

	        } catch (Exception e) {
	            e.printStackTrace();
	            Assert.fail("Test failed due to unexpected exception: " + e.getMessage());
	        }
	    }


	   
	    @Given("Users are on the Booking Page")
	    public void user_is_on_booking_page() throws InterruptedException {
//	        driver = Hooks.getDriver(); // ✅ Make sure WebDriver is initialized via Hooks
	    	driver=BaseClass.driver;
	        re = new ReusableFunctions(driver);
	        hp = new HomePage(driver);
	   	    bp = new BookingPage(driver);
	        logger.info("Navigating to Booking Page...");
	        Thread.sleep(3000);  // Optional: Replace with WebDriverWait
	        hp.clickBooking();
	    }

	    
	    @When("User clicks on the Book Now button with excel row {string}")
	    public void user_clicks_on_book_now(String rowIndex) throws InterruptedException {
//	        int index = Integer.parseInt(rowIndex);
//	        HashMap<String, String> data = BookingData.excelData.get(index - 1); // index-1 because Excel rows start at 1
//
//	        // Example usage
////	        String name = data.get("Name");
////	        String email = data.get("Email");
////	        String phone = data.get("Phone");
//	        
//	        bp.enterFirstName(data.get("FirstName"));
//		       bp.enterLastName(data.get("LastName"));
//		       bp.enterEmail(data.get("EmailId"));
//		       bp.enterPhoneNumber(data.get("PhoneNo"));
//		       bp.selectEventType(data.get("EventType"));
//		       bp.enterEventDate(data.get("EventDate"));
//		       bp.enterEventTime(data.get("EventTime"));
//		       bp.enterGuestCount(data.get("GuestCount"));
//		       bp.selectCateringService(data.get("CateringService"));
//		       bp.enterAddress(data.get("Address"));
//		       bp.selectCity(data.get("City"));
//		       bp.enterPincode(data.get("Pincode"));
//		       bp.enterEventDetail(data.get("EventDetails"));
//		       bp.clickBookNow();
	    	int index = Integer.parseInt(rowIndex);
	    	HashMap<String, String> data = BookingData.excelData.get(index - 1);
            bp=new BookingPage(driver);
	    	bp.fillBookingFormFromData(data);
	    	bp.clickBookNow(); // submit the form
	    }
	    

	    @Then("User should see validation messages for all required fields  {string}")
	    public void user_should_see_validation_messages_for_all_required_fields(String rowIndex) {
	        logger.info("Checking validation error messages for blank submission");       
	        int index = Integer.parseInt(rowIndex);
	        HashMap<String, String> data = BookingData.excelData.get(index - 1);
	        BookingPage bp = new BookingPage(BaseClass.getDriver());

	        if (data.get("FirstName").isEmpty()) {
	            assertEquals("Your first name is required", bp.getFirstNameError());
	        }
	        if (data.get("LastName").isEmpty()) {
	            assertEquals("Your last name is required", bp.getLastNameError());
	        }
	        if (data.get("PhoneNo").isEmpty()) {
	            assertEquals("Your phone number is required", bp.getPhoneError());
	        }
	        if (data.get("EmailId").isEmpty()) {
	           assertEquals("Your email id is required", bp.getEmailError());
	        }
	        if (data.get("EventType").isEmpty()) {
	            assertEquals("Your event type is required", bp.getEventTypeError());
	        }
	        if (data.get("EventDate").isEmpty()) {
	            assertEquals("Your event date is required", bp.getEventDateError());
	        }
	        if (data.get("EventTime").isEmpty()) {
	            assertEquals("Your event time is required", bp.getEventTimeError());
	        }
	        if (data.get("GuestCount").isEmpty()) {
	            assertEquals("Your guest count is required", bp.getGuestCountError());
	        }
	        if (data.get("CateringService").isEmpty()) {
	            assertEquals("Your catering option is required", bp.getCateringError());
	        }
	        if (data.get("Address").isEmpty()) {
	            assertEquals("Your address is required", bp.getAddressError());
	        }
	        if (data.get("City").isEmpty()) {
	            assertEquals("Your city is required", bp.getCityError());
	        }
	        if (data.get("Pincode").isEmpty()) {
	            assertEquals("Your pincode is required", bp.getPincodeError());
	        }
//	       
	    }
	    
	    @Given("The Users are on the Booking Page")
	    public void the_user_is_on_booking_page() throws InterruptedException {
//	        driver = Hooks.getDriver(); // ✅ Make sure WebDriver is initialized via Hooks
	    	driver=BaseClass.driver;
	        re = new ReusableFunctions(driver);
	        hp = new HomePage(driver);
	        bp = new BookingPage(driver);
	        logger.info("Navigating to Booking Page...");
	        Thread.sleep(3000);  // Optional: Replace with WebDriverWait
	        hp.clickBooking();
	    }

	    @When("fills the booking form with the following detail excel row {string}")
	    public void fills_the_booking_form_with_following_detail(String rowIndex) throws IOException {
	    	 logger.info("Filling booking form with provided data");
	    	 int index = Integer.parseInt(rowIndex);
		        HashMap<String, String> data = BookingData.excelData.get(index - 1); // index-1 because Excel rows start at 1
	    	 
	    	 
	    	 bp.enterFirstName(data.get("FirstName"));
		       bp.enterLastName(data.get("LastName"));
		       bp.enterEmail(data.get("EmailId"));
		       bp.enterPhoneNumber(data.get("PhoneNo"));
		       bp.selectEventType(data.get("EventType"));
		       bp.enterEventDate(data.get("EventDate"));
		       bp.enterEventTime(data.get("EventTime"));
		       bp.enterGuestCount(data.get("GuestCount"));
		       bp.selectCateringService(data.get("CateringService"));
		       bp.enterAddress(data.get("Address"));
		       bp.selectCity(data.get("City"));
		       bp.enterPincode(data.get("Pincode"));
		       bp.enterEventDetail(data.get("EventDetails"));
	    	 
	    }
	    
	    @When("clicks on the Book Now buttons by the user")
	    public void clicks_on_book_now_button() throws InterruptedException {
	        logger.info("Clicked on Book Now without filling form");
//	        bp = new BookingPage(driver);
	        bp.clickBookNow();
	    }

	    @Then("User should see an error message indicating an invalid email format {string}")
	    public void user_should_see_invalid_email_error(String rowIndex) {
	        logger.info("Verifying error for invalid email");
//	        assertEquals("Invalid email", bp.getEmailError());
	        validateBookingOutcome(rowIndex);
	    }

	    
	    @Given(" launching the Booking Pages by user")
	    public void launching_the_booking_page() throws InterruptedException {
//	        driver = Hooks.getDriver(); // ✅ Make sure WebDriver is initialized via Hooks
	    	driver=BaseClass.driver;
	        re = new ReusableFunctions(driver);
	        hp = new HomePage(driver);
	        bp = new BookingPage(driver);
	        logger.info("Navigating to Booking Page...");
	        Thread.sleep(3000);  // Optional: Replace with WebDriverWait
	        hp.clickBooking();
	    }
	    
	    @When("  User fills the booking form with following details invalid phoneno excel row {string}")
	    public void user_fills_the_booking_form_with_following_details_invalid_phoneno(String rowIndex) throws IOException {
	    	 logger.info("Filling booking form with provided data");
//	    	
         	 int index = Integer.parseInt(rowIndex);
		        HashMap<String, String> data = BookingData.excelData.get(index - 1); // index-1 because Excel rows start at 1

		        // Example usage
//		        String name = data.get("Name");
//		        String email = data.get("Email");
//		        String phone = data.get("Phone");
		        
		        bp.enterFirstName(data.get("FirstName"));
			       bp.enterLastName(data.get("LastName"));
			       bp.enterEmail(data.get("EmailId"));
			       bp.enterPhoneNumber(data.get("PhoneNo"));
			       bp.selectEventType(data.get("EventType"));
			       bp.enterEventDate(data.get("EventDate"));
			       bp.enterEventTime(data.get("EventTime"));
			       bp.enterGuestCount(data.get("GuestCount"));
			       bp.selectCateringService(data.get("CateringService"));
			       bp.enterAddress(data.get("Address"));
			       bp.selectCity(data.get("City"));
			       bp.enterPincode(data.get("Pincode"));
			       bp.enterEventDetail(data.get("EventDetails"));
	    }
	    @When("   click on the Book Now buttons by user")
	    public void click_on_the_book_now_button() throws InterruptedException {
	        logger.info("Clicked on Book Now without filling form");
//	        bp = new BookingPage(driver);
	        bp.clickBookNow();
	    }

	    @Then("  User should see an error message indicating phone number must be numeric {string}")
	    public void user_should_see_an_error_message_indicating_phone_number_must_be_numeric(String rowIndex) {
	        logger.info("Verifying error for non-numeric phone number");
//	        assertEquals("Phone number must be numeric", bp.getPhoneError());
	        validateBookingOutcome(rowIndex);
	    }
	    

	    
	    @Given("  User launching  the Booking Page")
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
	    @When("  User fills the booking form with following valid data  excel row {string}")
	    public void user_fills_the_booking_form_with_following_valid_data_excel_row(String rowIndex) throws IOException {
	        // Write code here that turns the phrase above into concrete actions
	    	logger.info("Filling booking form with provided data");
//	   	 
	    	int index = Integer.parseInt(rowIndex);
	        HashMap<String, String> data = BookingData.excelData.get(index - 1); // index-1 because Excel rows start at 1

	        // Example usage
//	        String name = data.get("Name");
//	        String email = data.get("Email");
//	        String phone = data.get("Phone");
	        
	        bp.enterFirstName(data.get("FirstName"));
		       bp.enterLastName(data.get("LastName"));
		       bp.enterEmail(data.get("EmailId"));
		       bp.enterPhoneNumber(data.get("PhoneNo"));
		       bp.selectEventType(data.get("EventType"));
		       bp.enterEventDate(data.get("EventDate"));
		       bp.enterEventTime(data.get("EventTime"));
		       bp.enterGuestCount(data.get("GuestCount"));
		       bp.selectCateringService(data.get("CateringService"));
		       bp.enterAddress(data.get("Address"));
		       bp.selectCity(data.get("City"));
		       bp.enterPincode(data.get("Pincode"));
		       bp.enterEventDetail(data.get("EventDetails"));
	    }
	    @When("  clicks on the BookNow button by the user")
	    public void clicks_on_the_book_now_button() throws InterruptedException {
	        // Write code here that turns the phrase above into concrete actions
	    	 logger.info("Clicked on Book Now without filling form");
//	       bp = new BookingPage(driver);
	         bp.clickBookNow();
	    }
	    @Then("  User should see a confirmation message {string}")
	    public void user_should_see_a_confirmation_message(String rowIndex) throws InterruptedException {
	        // Write code here that turns the phrase above into concrete actions
	    	logger.info("Verifying booking confirmation message");
//	        assertEquals("Your Booking has been Confirmed !", bp.getConfirmationMessage());
	    	validateBookingOutcome(rowIndex);
	    }
	    	
	    

	    
	    
	    
	 // ✅ helper method to fill the form
	    private void fillForm(Map<String, String> data) {
	        bp.enterFirstName(data.get("FirstName"));
	       bp.enterLastName(data.get("LastName"));
	       bp.enterPhoneNumber(data.get("PhoneNo"));
	       bp.enterEmail(data.get("EmailId"));
	       bp.selectEventType(data.get("EventType"));
	       bp.enterEventDate(data.get("EventDate"));
	       bp.enterEventTime(data.get("EventTime"));
	       bp.enterGuestCount(data.get("GuestCount"));
	       bp.selectCateringService(data.get("CateringService"));
	       bp.enterAddress(data.get("Address"));
	       bp.selectCity(data.get("City"));
	       bp.enterPincode(data.get("Pincode"));
	       bp.enterEventDetail(data.get("EventDetail"));
	    }

}
