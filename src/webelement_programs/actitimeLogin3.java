package webelement_programs;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

/* program for actitime login using xpath*/
public class actitimeLogin3 {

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
		driver.findElement(By.xpath("//input[@name='username']")).sendKeys("admin");
		/* identifies password and enters the data */
		driver.findElement(By.xpath("//input[@name='pwd']")).sendKeys("manager");
		/* identifies login button and clicks */
		driver.findElement(By.xpath("//a[@id='loginButton']")).sendKeys(Keys.ENTER);
	
	}
}
