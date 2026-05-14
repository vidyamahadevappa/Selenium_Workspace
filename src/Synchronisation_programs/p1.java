package Synchronisation_programs;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
/* program for implicitly wait */
public class p1 {
	public static void main(String[] args) throws InterruptedException {
		/* sets the path for chromedriver.exe */
		System.setProperty("webdriver.chrome.driver", "./drivers/chromedriver.exe");
		/* opens chrome browser */
		WebDriver driver = new ChromeDriver();
		
		/*defines an implicitly wait of 30 sec*/
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	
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

		/* identifies users button and clicks */
		driver.findElement(By.xpath("//a[@class='content user']")).click();
		
	}

}
