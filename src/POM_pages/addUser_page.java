package POM_pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
/* POM class for adduser page*/
public class addUser_page {

	/* identifies firstname */
	@FindBy(xpath = "(//input[@name='firstName'])[2]")
	public WebElement tbFirstname;
	
	/* identifies lastname */
	@FindBy(xpath = "(//input[@name='lastName'])[2]")
	public WebElement tbLastname;
	
	/* identifies email */
	@FindBy(xpath = "(//input[@name='email'])[2]")
	public WebElement tbEmail;
	
	/* identifies save and send invitations */
	@FindBy(xpath = "//div[text()='Save & Send Invitation']")
	public WebElement btnSave;
	
	public addUser_page(WebDriver driver) {
		/* intialises the webelements */
		PageFactory.initElements(driver, this);
	}
}
