package POM_pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

/* POM class for actitime landing page*/
public class actitimeEnterTimeTrack_page2 {

	/* identifies tasks */
	@FindBy(xpath = "//a[@class='content tasks']")
	private WebElement lnkTasks;

	/* identifies reports */
	@FindBy(xpath = "//a[@class='content reports']")
	private WebElement lnkReports;

	/* identifies users */
	@FindBy(xpath = "//a[@class='content users']")
	private WebElement lnkUsers;

	/* identifies logout button */
	@FindBy(id = "logoutLink")
	private WebElement btnLogout;
	
	public actitimeEnterTimeTrack_page2(WebDriver driver) {
		/* intialises the webelements */
		PageFactory.initElements(driver, this);
	}
	/* method to click on logout button */
	public void clickLogout() {
		this.btnLogout.click();
	}
	
	/* method to click on reports */
	public void clickReports() {
		this.lnkReports.click();
	}
	
	/* method to click on  Tasks */
	public void clickTasks() {
		this.lnkTasks.click();
	}
	
	/* method to click on users */
	public void clickUsers() {
		this.lnkUsers.click();
	}
}
