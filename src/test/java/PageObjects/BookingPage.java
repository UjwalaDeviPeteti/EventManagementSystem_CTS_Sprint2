package PageObjects;

import java.util.HashMap;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import Reusable.ReusableFunctions;

public class BookingPage {
    WebDriver driver;
    ReusableFunctions re;
    HomePage hp;
    public BookingPage(WebDriver driver) {
        this.driver = driver;
        re = new ReusableFunctions(driver);
      
        PageFactory.initElements(driver, this); // ✅ ADD THIS LINE
        hp=new HomePage(driver);
    }
    
    
	
	@FindBy(xpath="//input[@id='firstName']")
	WebElement firstName;
	
	@FindBy(xpath="//input[@id='lastName']")
	WebElement lastName;
	
	@FindBy(xpath="//input[@id='phoneNo']")
	WebElement phoneNo;
	
	@FindBy(xpath="//input[@id='emaiId']")
	WebElement emailId;
	
	@FindBy(xpath="//select[@id='eventType']")
	WebElement eventType;
	
	@FindBy(xpath="//input[@id='eventDate']")
	WebElement eventDate;
	
	@FindBy(xpath="//input[@id='eventTime']")
	WebElement eventTime;
	
	
	@FindBy(xpath="//input[@id='guestCount']")
	WebElement guestCount;
	
//	@FindBy(xpath="//label[normalize-space()='Catering Service']")
//	WebElement service;
//	
	@FindBy(xpath="//input[@id='vegFood']")
	WebElement vegOption;

	@FindBy(xpath="//input[@id='nonVegFood']")
	WebElement nonVegOption;
	
	@FindBy(xpath="//input[@id='address']")
	WebElement address;
	
	@FindBy(xpath="//select[@id='city']")
	WebElement city;
	
	@FindBy(xpath="//input[@id='pincode']")
	WebElement pincode;
	
	@FindBy(xpath="//textarea[@id='eventDetail']")
	WebElement eventDetail;
	
	@FindBy(xpath="//button[@id='book-now']")
	WebElement booknow;
	
	@FindBy(xpath="//button[@id='reset-now']")
	WebElement resetnow;
	
	@FindBy(id="bookingconfirm")
	public WebElement confirmMessage;

	@FindBy(id="ttab")
	public WebElement tableDetails;
	
	
	// Validation Messages
	@FindBy(xpath = "//input[@id='firstName']/following-sibling::div")
	WebElement firstNameError;

	@FindBy(xpath = "//input[@id='lastName']/following-sibling::div")
	WebElement lastNameError;

	@FindBy(xpath = "//input[@id='phoneNo']/following-sibling::div")
	WebElement phoneError;

	@FindBy(xpath = "//input[@id='emaiId']/following-sibling::div")
	WebElement emailError;

	@FindBy(xpath = "//select[@id='eventType']/following-sibling::div")
	WebElement eventTypeError;

	@FindBy(xpath = "//input[@id='eventDate']/following-sibling::div")
	WebElement eventDateError;

	@FindBy(xpath = "//input[@id='eventTime']/following-sibling::div")
	WebElement eventTimeError;

	@FindBy(xpath = "//input[@id='guestCount']/following-sibling::div")
	WebElement guestCountError;

	@FindBy(xpath = "//input[@id='vegFood']/ancestor::div/following-sibling::div")
	WebElement cateringError;

	@FindBy(xpath = "//input[@id='address']/following-sibling::div")
	WebElement addressError;

	@FindBy(xpath = "//select[@id='city']/following-sibling::div")
	WebElement cityError;

	@FindBy(xpath = "//input[@id='pincode']/following-sibling::div")
	WebElement pincodeError;

	
	
	
	
	// First Name
	public  void enterFirstName(String fname) {
//		 System.out.println("Entering first name: " + fname);
//		 new WebDriverWait(driver, Duration.ofSeconds(10))
//	        .until(ExpectedConditions.visibilityOf(firstName));
//	    firstName.sendKeys(fname);
	    re.enterText(firstName, fname);
		
	}

	// Last Name
	public void enterLastName(String lname) {
		
	    lastName.sendKeys(lname);
	}

	// Phone Number
	public void enterPhoneNumber(String phone) {
	    phoneNo.sendKeys(phone);
	}

	// Email ID
	public void enterEmail(String email) {
	    emailId.sendKeys(email);
	}

	// Event Type (Dropdown)
	public void selectEventType(String type) {
	    Select select = new Select(eventType);
	    select.selectByVisibleText(type);
	}

	// Event Date
	public void enterEventDate(String date) {
	    eventDate.sendKeys(date);
	}

	// Event Time
	public void enterEventTime(String time) {
	    eventTime.sendKeys(time);
	}

	// Guest Count
	public void enterGuestCount(String count) {
	    guestCount.sendKeys(count);
	}

	// Catering Service (Checkbox or Label)
	public void selectCateringService(String types) {
	    if (types.equalsIgnoreCase("veg")) {
	        if (!vegOption.isSelected()) {
	            vegOption.click();
	        }
	    } else if (types.equalsIgnoreCase("nonveg")) {
	        if (!nonVegOption.isSelected()) {
	            nonVegOption.click();
	        }
	    } else {
	        throw new IllegalArgumentException("Invalid catering type: " + types);
	    }
	}

//	public void selectService() {
//	    service.click();
//	}

	// Address
	public void enterAddress(String addr) {
	    address.sendKeys(addr);
	}

	// City (Dropdown)
	public void selectCity(String cityName) {
	    Select select = new Select(city);
	    select.selectByVisibleText(cityName);
	}

	// Pincode
	public void enterPincode(String pin) {
	    pincode.sendKeys(pin);
	}

	// Event Detail
	public void enterEventDetail(String detail) {
	    eventDetail.sendKeys(detail);
	}

	// Book Now Button
	public void clickBookNow() throws InterruptedException {
		
		hp.clickBooking();
		Thread.sleep(5000);
		
//	    booknow.click();
//		re=new ReusableFunctions(driver);
		re.waitForElementToBeClickable(booknow);  // waits until clickable
        booknow.click(); 
		
	}

	// Reset Now Button
	public void clickResetNow() {
////	    resetnow.click();
//		re=new ReusableFunctions(driver);
		re.waitForElementToBeClickable(resetnow);  // waits until clickable
		 resetnow.click();
       
		
	}

	
	//Message after clicking submit
	public String getConfirmationMessage()  {
	    String message= confirmMessage.getText();
	    String details=tableDetails.getText();
	    System.out.println(details);
		return message;

}
	
	public boolean isConfirmationMessageDisplayed() {
	    try {
	        String msg = getConfirmationMessage();  // Your existing method
	        return msg.contains("success") || msg.contains("Confirmed");
	    } catch (Exception e) {
	        return false;
	    }
	}
	
	
	public void fillBookingFormFromData(HashMap<String, String> data) {
	    enterFirstName(data.getOrDefault("FirstName", ""));
	    enterLastName(data.getOrDefault("LastName", ""));
	    enterPhoneNumber(data.getOrDefault("PhoneNo", ""));
	    enterEmail(data.getOrDefault("EmailId", ""));

	    // Safely handle dropdowns
	    String type = data.get("EventType");
	    if (type != null && !type.trim().isEmpty()) {
	        selectEventType(type.trim());
	    }

	    enterEventDate(data.getOrDefault("EventDate", ""));
	    enterEventTime(data.getOrDefault("EventTime", ""));
	    enterGuestCount(data.getOrDefault("GuestCount", ""));

	    // Catering checkboxes
	    String catering = data.getOrDefault("CateringService", "");
	    if (!catering.trim().isEmpty()) {
	        selectCateringService(catering.trim());
	    }

	    enterAddress(data.getOrDefault("Address", ""));
	    
	    String cityVal = data.get("City");
	    if (cityVal != null && !cityVal.trim().isEmpty()) {
	        selectCity(cityVal.trim());
	    }

	    enterPincode(data.getOrDefault("Pincode", ""));
	    enterEventDetail(data.getOrDefault("EventDetails", ""));
	}

////	
////	
//	public void fillBookingFormFromData(HashMap<String, String> data) {
//	    enterFirstName(data.getOrDefault("FirstName", ""));
//	    enterLastName(data.getOrDefault("LastName", ""));
//	    enterEmail(data.getOrDefault("EmailId", ""));
//	    enterPhoneNumber(data.getOrDefault("PhoneNo", ""));
//	    selectEventType(data.getOrDefault("EventType", ""));
//	    enterEventDate(data.getOrDefault("EventDate", ""));
//	    enterEventTime(data.getOrDefault("EventTime", ""));
//	    enterGuestCount(data.getOrDefault("GuestCount", ""));
//	    selectCateringService(data.getOrDefault("CateringService", ""));
//	    enterAddress(data.getOrDefault("Address", ""));
//	    selectCity(data.getOrDefault("City", ""));
//	    enterPincode(data.getOrDefault("Pincode", ""));
//	    enterEventDetail(data.getOrDefault("EventDetails", ""));
//	}

	

    
	
	
	
	//error fields
	public String getFirstNameError() {
	    return firstNameError.getText().trim();
	}

	public String getLastNameError() {
	    return lastNameError.getText().trim();
	}

	public String getPhoneError() {
	    return phoneError.getText().trim();
	}

	public String getEmailError() {
	    return emailError.getText().trim();
	}

	public String getEventTypeError() {
	    return eventTypeError.getText().trim();
	}

	public String getEventDateError() {
	    return eventDateError.getText().trim();
	}

	public String getEventTimeError() {
	    return eventTimeError.getText().trim();
	}

	public String getGuestCountError() {
	    return guestCountError.getText().trim();
	}

	public String getCateringError() {
	    return cateringError.getText().trim();
	}

	public String getAddressError() {
	    return addressError.getText().trim();
	}

	public String getCityError() {
	    return cityError.getText().trim();
	}

	public String getPincodeError() {
	    return pincodeError.getText().trim();
	}


}
