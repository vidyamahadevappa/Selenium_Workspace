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

public class adduserScript2 {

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

		/* creates the object of actitimeLogin_page2 */
		actitimeLogin_page2 ob1 = new actitimeLogin_page2(driver);
		/* enters username ,password and clicks on login button */
		ob1.login("admin", "manager");

		/* creates the object of actitimeEnterTimeTrack_page2 */
		actitimeEnterTimeTrack_page2 ob2 = new actitimeEnterTimeTrack_page2(driver);
		/* clicks on users */
		ob2.clickUsers();

		/* creates the object of actitimeUserList_page2 */
		actitimeUserList_page2 ob3 = new actitimeUserList_page2(driver);
		/* clicks on new user */
		ob3.clickNewUser();

		/* pauses for 2 sec */
		Thread.sleep(2000);

		/* creates the object of addUser_page2 */
		addUser_page2 ob4 = new addUser_page2(driver);
		/* creates a new user */
		ob4.createUser("abhi", "b", "abc@gmail.com");
	}
}
