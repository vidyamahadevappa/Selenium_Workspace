package webelement_programs;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

/* program for facebook login using xpath*/
public class facebookLogin3 {

	public static void main(String[] args) {
		/* sets the path for chromedriver.exe */
		System.setProperty("webdriver.chrome.driver", "./drivers/chromedriver.exe");
		/* opens chrome browser */
		WebDriver driver = new ChromeDriver();
		/* maximizes the browser */
		driver.manage().window().maximize();
		/* fetches the webpage and waits until the page is loaded */
		driver.get("https://www.facebook.com/");
		/* identifies username and enters the data */
		driver.findElement(By.xpath("//input[@name='email']")).sendKeys("abhi");
		/* identifies password and enters the data */
		driver.findElement(By.xpath("//input[@id='pass']")).sendKeys("12345");
		/* identifies login button and clciks */
		driver.findElement(By.xpath("//button[@name='login']")).submit();

	}
}



