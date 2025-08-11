package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import Reusable.ReusableFunctions;

public class ContactUsPage extends BasePage {
     HomePage hp;
     ReusableFunctions re;
	public ContactUsPage(WebDriver driver) {
		super(driver);
		hp=new HomePage(driver);
		re = new ReusableFunctions(driver);
		
	}

	
	@FindBy(xpath="//input[@id='contact_name']")
	WebElement contactName;
	
	@FindBy(xpath="//input[@id='contact_email']")
	WebElement contactEmail;
	
	@FindBy(xpath="//input[@id='contact_subject']")
	WebElement contactSubject;
	
	@FindBy(xpath="//textarea[@id='contact_message']")
	WebElement contactMessage;
	
	@FindBy(xpath="//button[@id='message']")
	WebElement message;
	
	
	@FindBy(id="mesgtab")
	public WebElement confirm;
	
	
	
	@FindBy(id="contactEmailErr")
	public WebElement emailerr;
	
	
	
//	@FindBy(xpath="")
	
	
	public void setContactName(String name) {
	    contactName.clear();
	    contactName.sendKeys(name);
	}

	public void setContactEmail(String email) {
	    contactEmail.clear();
	    contactEmail.sendKeys(email);
	}

	public void setContactSubject(String subject) {
	    contactSubject.clear();
	    contactSubject.sendKeys(subject);
	}

	public void setContactMessage(String messageText) {
	    contactMessage.clear();
	    contactMessage.sendKeys(messageText);
	}

	public void clickSendMessage() throws InterruptedException {
		hp.clickContactUs();
		Thread.sleep(5000);
		re.waitForElementToBeClickable(message); 
	    message.click();
	}
	
	public String getEmailError() {
	    return emailerr.getText().trim();
	}

	public String getConfirmationMessage()  {
	    String message= confirm.getText();
		return message;

}
	public boolean isConfirmationMessageDisplayed() {
	    try {
	        String msg = getConfirmationMessage();  // Your existing method
	        return msg.contains("sent") || msg.contains("Confirmed");
	    } catch (Exception e) {
	        return false;
	    }
	}
	

	

}
