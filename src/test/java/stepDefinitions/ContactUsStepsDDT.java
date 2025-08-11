package stepDefinitions;

import static org.junit.Assert.assertEquals;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Properties;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;

import Base.BaseClass;
import PageObjects.ContactUsPage;
import PageObjects.HomePage;
import Reusable.ReusableFunctions;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import utilities.ContactData;

public class ContactUsStepsDDT {
	

    WebDriver driver;
    HomePage hp;
    ContactUsPage cp;
    ReusableFunctions re;
    
   
    private static final Logger logger = LogManager.getLogger(BaseClass.class);
    public void validateContactOutcome(String rowIndex) {
        int index = Integer.parseInt(rowIndex);
        HashMap<String, String> data = ContactData.excelData.get(index - 1);
        String exp_res = data.get("Result");  // Valid or Invalid

        try {
            boolean isConfirmationDisplayed = cp.isConfirmationMessageDisplayed();  // true if success message appears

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


    


        @Given("User is on the Contact Us Pages")
        public void user_is_on_the_contact_us_page() throws InterruptedException {
            // Code to navigate to the Contact Us page
            System.out.println("Navigated to Contact Us Page");
            driver=BaseClass.driver;
            re = new ReusableFunctions(driver);
            hp = new HomePage(driver);
       	    cp = new ContactUsPage(driver);
            logger.info("Navigating to Booking Page...");
            Thread.sleep(3000);  // Optional: Replace with WebDriverWait
            hp.clickContactUs();
        }

        @When("User enters in the Email ID field from excel data {string}")
        public void user_enters_in_the_email_id_field(String rowIndex) throws IOException {
            // Code to enter an invalid email into the email field
            System.out.println("Entered invalid email");
            logger.info("Filling booking form with provided data");
//          	 File f=new File("src/test/resources/Configuration/config4.properties");
//          	 FileInputStream fis=new FileInputStream(f);
//          	 Properties data=new Properties();
//          	 data.load(fis);
//          	 cp.setContactName(data.getProperty("Name"));
//             cp.setContactEmail(data.getProperty("Email"));
//             cp.setContactSubject(data.getProperty("Subject"));
//             cp.setContactMessage(data.getProperty("Message"));
            int index = Integer.parseInt(rowIndex);
	        HashMap<String, String> data = ContactData.excelData.get(index - 1);
	        cp.setContactName(data.get("Name"));
            cp.setContactEmail(data.get("Email"));
            cp.setContactSubject(data.get("Subject"));
            cp.setContactMessage(data.get("Message"));
             
            
        }

     
        @When("clicking on the submit button by user")
        public void clicks_on_the_submit_button() throws InterruptedException {
            // Code to click the submit button
            System.out.println("Clicked on submit button");
            cp.clickSendMessage();
        }

        @Then("User should see an error message indicating an invalid mail {string}")
        public void user_should_see_an_error_message_indicating_an_invalid_email_format(String rowIndex) throws InterruptedException {
            // Code to verify the error message
            System.out.println("Verified error message for invalid email");
            logger.info("Verifying error for non-numeric phone number");
            Thread.sleep(5000);
//            assertEquals("email is not valid", cp.getEmailError());
            validateContactOutcome(rowIndex);
        }

        @Given("Users are on the Contact Page")
        public void user_is_on_the_contact_page() throws InterruptedException {
            // Code to navigate to Contact Page (if different)
            System.out.println("Navigated to Contact Page");
            System.out.println("Navigated to Contact Us Page");
            driver=BaseClass.driver;
            re = new ReusableFunctions(driver);
            hp = new HomePage(driver);
       	    cp = new ContactUsPage(driver);
            logger.info("Navigating to Booking Page...");
            Thread.sleep(3000);  // Optional: Replace with WebDriverWait
            hp.clickContactUs();
        }

        @When("User fills all the fields with valid details from excel data {string}")
        public void user_fills_all_the_fields_with_valid_details(String rowIndex) throws IOException {
            // Code to enter all valid form details
            System.out.println("Filled all fields with valid details");
            logger.info("Filling booking form with provided data");
//         	 File f=new File("src/test/resources/Configuration/config5.properties");
//         	 FileInputStream fis=new FileInputStream(f);
//         	 Properties data=new Properties();
//         	 data.load(fis);
//         	 cp.setContactName(data.getProperty("Name"));
//            cp.setContactEmail(data.getProperty("Email"));
//            cp.setContactSubject(data.getProperty("Subject"));
//            cp.setContactMessage(data.getProperty("Message"));
            int index = Integer.parseInt(rowIndex);
	        HashMap<String, String> data = ContactData.excelData.get(index - 1);
	        cp.setContactName(data.get("Name"));
            cp.setContactEmail(data.get("Email"));
            cp.setContactSubject(data.get("Subject"));
            cp.setContactMessage(data.get("Message"));
             
        }

        @When("clicks on the submit button by the user")
        public void clicks_on_the_submit_button_by_user() throws InterruptedException {
            // Code to click the submit button
       
         // Code to click the submit button
            System.out.println("Clicked on submit button");
            cp.clickSendMessage();
        }

       

        @Then("User should see a success confirmation message {string}")
        public void user_should_see_a_success_confirmation_message(String rowIndex) throws InterruptedException {
            // Code to verify the success confirmation message
            System.out.println("Verified success confirmation message");
            Thread.sleep(5000);
//            assertEquals("Your message has been sent !", cp.getConfirmationMessage());
            validateContactOutcome(rowIndex);
        }
    }



