package POM_pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

/* POM class for actitime login page*/
public class actitimeLogin_page2 {

	/* identifies username */
	@FindBy(name = "username")
	private WebElement tbUsername;

	/* identifies password */
	@FindBy(name = "pwd")
	private WebElement tbPassword;

	/* identifies login button */
	@FindBy(id = "loginButton")
	private WebElement btnLogin;
	
	

	public actitimeLogin_page2(WebDriver driver) {
		/* intialises the webelements */
		PageFactory.initElements(driver, this);
	}

	/* method to enter the data into username */
	public void setUsername(String un) {
		this.tbUsername.sendKeys(un);
	}

	/* method to enter the data into password */
	public void setPassword(String pw) {
		this.tbPassword.sendKeys(pw);
	}
    
	/* method to click on login button */
	public void clickLogin() {
		this.btnLogin.click();
	}
	
	/* method to login */
	public void login(String un,String pw) {
		this.tbUsername.sendKeys(un);
		this.tbPassword.sendKeys(pw);
		this.btnLogin.click();
	}
}
