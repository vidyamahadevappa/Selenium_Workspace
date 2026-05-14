package Synchronisation_programs;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/* program for explicit wait */
public class p4 {
	public static void main(String[] args) throws InterruptedException {
		/* sets the path for chromedriver.exe */
		System.setProperty("webdriver.chrome.driver", "./drivers/chromedriver.exe");
		/* opens chrome browser */
		WebDriver driver = new ChromeDriver();
		
		/* creates an Object of WebDriverWait*/
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(30));
		
		/* maximizes the browser */
		driver.manage().window().maximize();
		/* fetches the webpage and waits until the page is loaded */
		driver.get("https://demo.actitime.com/login.do");
		/* identifies username and enters the data */
		driver.findElement(By.name("username")).sendKeys("admin");
		/* identifies password and enters the data */
		driver.findElement(By.name("pwd")).sendKeys("manager");
		/* identifies login button and clicks */
		driver.findElement(By.id("loginButton")).click();
		
		/* waits until the login button is invisible */
		wait.until(ExpectedConditions.
				invisibilityOfElementLocated(By.id("loginButton")));
		/* waits until the users button is visible */
		wait.until(ExpectedConditions.
				visibilityOfElementLocated(By.xpath("//a[@class='content users']")));
		

		/* identifies users button and clicks */
		driver.findElement(By.xpath("//a[@class='content users']")).click();
		
	}

}
