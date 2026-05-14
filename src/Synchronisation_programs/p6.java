package Synchronisation_programs;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
/* program for fluent wait */
public class p6 {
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
		/* identifies login button and clicks */
		driver.findElement(By.id("loginButton")).click();
	
		/* creates an object of Fluent wait*/
		FluentWait wait=new FluentWait(driver);
		/* specifies the polling period */
		wait.pollingEvery(Duration.ofMillis(250));
		/* specifies the timeout period */
		wait.withTimeout(Duration.ofSeconds(30));
		/* ignores Exception */
		wait.ignoring(NoSuchElementException.class);
		/* waits until the visibility of users Element */
		wait.until(ExpectedConditions.
		  visibilityOfElementLocated(By.xpath("//a[@class='content users']")));

		/* identifies users button and clicks */
		driver.findElement(By.xpath("//a[@class='content users']")).click();

	}

}
