package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Reusable.ReusableFunctions;

public class HomePage {
	ReusableFunctions re;
	WebDriver driver;

	public HomePage(WebDriver driver) {
//		super(driver);
		this.driver=driver;
		this.re = new ReusableFunctions(driver);
		PageFactory.initElements(driver,this);
	}
	
	
	@FindBy(xpath="//a[text()='Booking']")
	WebElement booking;
	
	@FindBy(xpath="//a[text()='Contact Us']")
	WebElement contactus;
	
	
//	public void clickBooking()
//	{
////		booking.click();
//		re=new ReusableFunctions(driver);
//		re.waitForElementToBeVisible(booking);  // waits until clickable
//        re.clickElement(booking);
//	}
//	public void clickContactUs()
//	{
////		contactus.click();
//		re=new ReusableFunctions(driver);
//		re.waitForElementToBeVisible(contactus);  // waits until clickable
//		re.clickElement(contactus);
//        
//	}
	public void clickBooking() throws InterruptedException {
//	    re = new ReusableFunctions(driver);
	    re.waitForElementToBeClickable(booking);  // use clickable wait
	   booking.click();
	   System.out.print("clicked on booking");
	   Thread.sleep(5000);
	}

	public void clickContactUs() throws InterruptedException {
//	    re = new ReusableFunctions(driver);
	    re.waitForElementToBeClickable(contactus);  // use clickable wait
//	    re.clickElement(contactus);
	    contactus.click();
	    System.out.print("clicked on contactus");
	    Thread.sleep(5000);
	    
	}
}