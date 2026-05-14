package POM_scripts;

import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import POM_pages.actitimeEnterTimeTrack_page;
import POM_pages.actitimeLogin_page;
import POM_pages.actitimeUserList_page;
import POM_pages.addUser_page;

public class adduserScript {

	public static void main(String[] args) throws InterruptedException {
		/* sets the path for chromedriver.exe */
		System.setProperty("webdriver.chrome.driver", "./drivers/chromedriver.exe");
		/* opens chrome browser */
		WebDriver driver = new ChromeDriver();
		/* defines an implicitly wait of 30 sec */
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		/* maximizes the browser */
		driver.manage().window().maximize();
		/* fetches the webpage and waits until the page is loaded */
		driver.get("https://demo.actitime.com/login.do");

		/* creates the object of actitimeLogin_page */
		actitimeLogin_page ob1 = new actitimeLogin_page(driver);
		/* enters username */
		ob1.tbUsername.sendKeys("admin");
		/* enters password */
		ob1.tbPassword.sendKeys("manager");
		/* clicks on login button */
		ob1.btnLogin.click();

		/* creates the object of actitimeEnterTimeTrack_page */
		actitimeEnterTimeTrack_page ob2 = new actitimeEnterTimeTrack_page(driver);
		/* clicks on users button */
		ob2.lnkUsers.click();

		/* creates the object of actitimeUserList_page */
		actitimeUserList_page ob3 = new actitimeUserList_page(driver);
		/* clicks on usersnew user button */
		ob3.btnNewUser.click();

		/* pauses for 2 sec */
		Thread.sleep(2000);

		/* creates the object of addUser_page */
		addUser_page ob4 = new addUser_page(driver);
		/* enters firstname */
		ob4.tbFirstname.sendKeys("abhi");
		/* enters lasttname */
		ob4.tbLastname.sendKeys("b");
		/* enters email */
		ob4.tbEmail.sendKeys("abc@gmail.com");
		/* clicks on save button */
		ob4.btnSave.click();

	}
}
