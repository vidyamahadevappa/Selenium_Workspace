package POM_pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

/* POM class for users page*/
public class actitimeUserList_page2 {

	/* identifies Departments */
	@FindBy(xpath = "(//div[contains(text(),'Departments')])[1]")
	private WebElement btnDepartments;
	
	/* identifies New user */
	@FindBy(xpath = "//div[text()='New User']")
	private WebElement btnNewUser;
	
	/* identifies Bulk invitations */
	@FindBy(xpath = "//div[text()='Bulk Invitations']")
	private WebElement btnBulkInvitations;
	
	public actitimeUserList_page2(WebDriver driver) {
		/* intialises the webelements */
		PageFactory.initElements(driver, this);
	}
	
	/* method to click on Departments button */
	public void clickDepartments() {
		this.btnDepartments.click();
	}
	
	/* method to click on New user button */
	public void clickNewUser() {
		this.btnNewUser.click();
	}
	
	/* method to click on bulk invitations button */
	public void clickBulkInvitations() {
		this.btnBulkInvitations.click();
	}
}
