package Synchronisation_programs;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
/* program for explicit wait */
public class p2 {
	
	public static void main(String[] args) throws InterruptedException {
		/* sets the path for chromedriver.exe */
		System.setProperty("webdriver.chrome.driver", "./drivers/chromedriver.exe");
		/* opens chrome browser */
		WebDriver driver = new ChromeDriver();
		/* maximizes the browser */
		driver.manage().window().maximize();
		/* fetches the webpage and waits until the page is loaded */
		driver.get("https://demo.actitime.com/login.do");
		
		/* retrieves the title of login page */
		String actualLoginPageTitle = driver.getTitle();
		System.out.println(actualLoginPageTitle);
		
		/* identifies username and enters the data */
		driver.findElement(By.name("username")).sendKeys("admin");
		/* identifies password and enters the data */
		driver.findElement(By.name("pwd")).sendKeys("manager");
		/* identifies login button and clicks */
		driver.findElement(By.id("loginButton")).click();
		
		/* expected landing page title */
		String expectedLandingPageTitle="actiTIME - Enter Time-Track";
		/* creates an Object of WebDriverWait */
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(30));
		/* waits until the title of the webpage is expectedLandingPageTitle */
		wait.until(ExpectedConditions.titleIs(expectedLandingPageTitle));
		
		/* retrieves the title of landing page */
		String actualLandingPageTitle = driver.getTitle();
		System.out.println(actualLandingPageTitle);

	}
}
