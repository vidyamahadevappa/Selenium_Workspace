package POM_pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

/* POM class for actitime login page*/
public class actitimeLogin_page {
	
	/* identifies username */
	@FindBy(name = "username")
	public WebElement tbUsername;
	
	/* identifies password */
	@FindBy(name = "pwd")
	public WebElement tbPassword;
	
	/* identifies login button */
	@FindBy(id = "loginButton")
	public WebElement btnLogin;
	
	public actitimeLogin_page(WebDriver driver) {
		/* intialises the webelements */
		PageFactory.initElements(driver, this);
	}
}
