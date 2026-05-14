package POM_pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

/* POM class for users page*/
public class actitimeUserList_page {

	/* identifies Departments */
	@FindBy(xpath = "(//div[contains(text(),'Departments')])[1]")
	public WebElement btnDepartments;
	
	/* identifies New user */
	@FindBy(xpath = "//div[text()='New User']")
	public WebElement btnNewUser;
	
	/* identifies Bulk invitations */
	@FindBy(xpath = "//div[text()='Bulk Invitations']")
	public WebElement btnBulkInvitations;
	
	public actitimeUserList_page(WebDriver driver) {
		/* intialises the webelements */
		PageFactory.initElements(driver, this);
	}
}
