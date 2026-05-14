package POM_pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

/* POM class for actitime landing page*/
public class actitimeEnterTimeTrack_page {

	/* identifies tasks */
	@FindBy(xpath = "//a[@class='content tasks']")
	public WebElement lnkTasks;

	/* identifies reports */
	@FindBy(xpath = "//a[@class='content reports']")
	public WebElement lnkReports;

	/* identifies users */
	@FindBy(xpath = "//a[@class='content users']")
	public WebElement lnkUsers;

	/* identifies logout button */
	@FindBy(id = "logoutLink")
	public WebElement btnLogout;
	
	public actitimeEnterTimeTrack_page(WebDriver driver) {
		/* intialises the webelements */
		PageFactory.initElements(driver, this);
	}
}
