package webelement_programs;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

/* program for actitime login */

public class actitimeLogin1 {

	public static void main(String[] args) throws InterruptedException {
		/* sets the path for chromedriver.exe */
		System.setProperty("webdriver.chrome.driver", "./drivers/chromedriver.exe");
		/* opens chrome browser */
		WebDriver driver = new ChromeDriver();
		/* maximizes the browser */
		driver.manage().window().maximize();
		/* fetches the webpage and waits until the page is loaded */
		driver.get("https://demo.actitime.com/login.do");
		/* identifies username and enters the data */
		driver.findElement(By.name("username")).sendKeys("admin");
		/* identifies password and enters the data */
		driver.findElement(By.name("pwd")).sendKeys("manager");
		/* identifies login button and clciks */
		driver.findElement(By.id("loginButton")).click();

		/* pauses the execution for 3 sec */
		Thread.sleep(3000);
		/* expected landing page title */
		String expectedLandingPageTitle = "actiTIME - Enter Time-Track";
		/* expected landing page Url */
		String expectedLandingPageUrl = "https://demo.actitime.com/user/submit_tt.do";
		/* actual landing page title */
		String actualLandingPageTitle = driver.getTitle();
		/* actual landing page Url */
		String actualLandingPageUrl = driver.getCurrentUrl();
        /* validates the login */
		if (expectedLandingPageTitle.equals(actualLandingPageTitle)
				&& expectedLandingPageUrl.equals(actualLandingPageUrl)) {
			System.out.println("Pass:Login is successfull");
		} else {
			System.out.println("Fail:Login is Unsuccessfull");
		}
	}
}
