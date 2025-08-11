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
import PageObjects.ContactUsPage;
import PageObjects.HomePage;
import Reusable.ReusableFunctions;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class ContactUsSteps {
	

    WebDriver driver;
    HomePage hp;
    ContactUsPage cp;
    ReusableFunctions re;
    
   
    private static final Logger logger = LogManager.getLogger(BaseClass.class);

    


        @Given("User is on the Contact Us Page")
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

        @When("User enters in the Email ID field")
        public void user_enters_in_the_email_id_field() throws IOException {
            // Code to enter an invalid email into the email field
            System.out.println("Entered invalid email");
            logger.info("Filling booking form with provided data");
          	 File f=new File("src/test/resources/Configuration/config4.properties");
          	 FileInputStream fis=new FileInputStream(f);
          	 Properties data=new Properties();
          	 data.load(fis);
          	 cp.setContactName(data.getProperty("Name"));
             cp.setContactEmail(data.getProperty("Email"));
             cp.setContactSubject(data.getProperty("Subject"));
             cp.setContactMessage(data.getProperty("Message"));
             
            
        }

     
        @When("clicks on the submit button")
        public void clicks_on_the_submit_button() throws InterruptedException {
            // Code to click the submit button
            System.out.println("Clicked on submit button");
            cp.clickSendMessage();
        }

        @Then("User should see an error message indicating an invalid mail")
        public void user_should_see_an_error_message_indicating_an_invalid_email_format() throws InterruptedException {
            // Code to verify the error message
            System.out.println("Verified error message for invalid email");
            logger.info("Verifying error for non-numeric phone number");
            Thread.sleep(5000);
            assertEquals("email is not valid", cp.getEmailError());
        }

        @Given("User is on the Contact Page")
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

        @When("User fills all the fields with valid details")
        public void user_fills_all_the_fields_with_valid_details() throws IOException {
            // Code to enter all valid form details
            System.out.println("Filled all fields with valid details");
            logger.info("Filling booking form with provided data");
         	 File f=new File("src/test/resources/Configuration/config5.properties");
         	 FileInputStream fis=new FileInputStream(f);
         	 Properties data=new Properties();
         	 data.load(fis);
         	 cp.setContactName(data.getProperty("Name"));
            cp.setContactEmail(data.getProperty("Email"));
            cp.setContactSubject(data.getProperty("Subject"));
            cp.setContactMessage(data.getProperty("Message"));
        }

        @When("clicks on the submit button by user")
        public void clicks_on_the_submit_button_by_user() throws InterruptedException {
            // Code to click the submit button
       
         // Code to click the submit button
            System.out.println("Clicked on submit button");
            cp.clickSendMessage();
        }

       

        @Then("User should see a success confirmation message")
        public void user_should_see_a_success_confirmation_message() throws InterruptedException {
            // Code to verify the success confirmation message
            System.out.println("Verified success confirmation message");
            Thread.sleep(5000);
            assertEquals("Your message has been sent !", cp.getConfirmationMessage());
        }
    }



