package POM_scripts;

import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import POM_pages.actitimeEnterTimeTrack_page;
import POM_pages.actitimeEnterTimeTrack_page2;
import POM_pages.actitimeLogin_page;
import POM_pages.actitimeLogin_page2;
import POM_pages.actitimeUserList_page;
import POM_pages.actitimeUserList_page2;
import POM_pages.addUser_page;
import POM_pages.addUser_page2;
import POM_pages.initialisePages;
import apache_programs.p4;

public class adduserScript3 {

	public static void main(String[] args) throws Throwable {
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
		/* creates the object of initialisePages */
		initialisePages pages = new initialisePages(driver);
		/* log in to the app */
		pages.actitimeLogin.login(p4.getData("adduser", 1, 0), 
				                           p4.getData("adduser", 1, 1));
		/* clciks on users */
		pages.actitimeEnterTimeTrack.clickUsers();
		/* clicks on new user */
		pages.actitimeUserList.clickNewUser();
		/* pauses for 2 sec */
		Thread.sleep(2000);
		/* creates a new user */
		pages.addUser.createUser(p4.getData("adduser", 1, 2), 
				p4.getData("adduser", 1, 3), p4.getData("adduser", 1, 4));

	}
}
