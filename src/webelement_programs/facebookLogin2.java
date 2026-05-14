package webelement_programs;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

/* program for facebook login using cssSelector*/
public class facebookLogin2 {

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
		driver.findElement(By.cssSelector("input[id='email']")).sendKeys("abhi");
		/* identifies password and enters the data */
		driver.findElement(By.cssSelector("input[name='pass']")).sendKeys("12345");
		/* identifies login button and clciks */
		driver.findElement(By.cssSelector("button[name='login']")).click();
	}
}



