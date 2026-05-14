package POM_pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

/* POM class for adduser page*/
public class addUser_page2 {

	/* identifies firstname */
	@FindBy(xpath = "(//input[@name='firstName'])[2]")
	private WebElement tbFirstname;

	/* identifies lastname */
	@FindBy(xpath = "(//input[@name='lastName'])[2]")
	private WebElement tbLastname;

	/* identifies email */
	@FindBy(xpath = "(//input[@name='email'])[2]")
	private WebElement tbEmail;

	/* identifies save and send invitations */
	@FindBy(xpath = "//div[text()='Save & Send Invitation']")
	private WebElement btnSave;

	public addUser_page2(WebDriver driver) {
		/* intialises the webelements */
		PageFactory.initElements(driver, this);
	}

	/* method to enter firstname, lastname, email and clicks save button */
	public void createUser(String fn, String ln, String em) {
		this.tbFirstname.sendKeys(fn);
		this.tbLastname.sendKeys(ln);
		this.tbEmail.sendKeys(em);
		this.btnSave.click();

	}
}
