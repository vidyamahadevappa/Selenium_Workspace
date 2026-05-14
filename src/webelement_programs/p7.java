package webelement_programs;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
/* program for isDisplayed() */
public class p7 {

	public static void main(String[] args) {
		/* sets the path for chromedriver.exe */
		System.setProperty("webdriver.chrome.driver", "./drivers/chromedriver.exe");
		/* opens chrome browser */
		WebDriver driver = new ChromeDriver();
		/* maximizes the browser */
		driver.manage().window().maximize();
		/* fetches the webpage and waits until the page is loaded */
		driver.get("https://demo.actitime.com/login.do");
		/*identifies the text */
		WebElement text = driver.findElement(By.id("headerContainer"));
		/* checks whether the text is displayed */
		System.out.println(text.isDisplayed());
		/* validates whether text is displayed */
		if (text.isDisplayed()) {
			System.out.println("Pass:Login page is loaded");
		} else {
			System.out.println("Fail:Login page is not loaded");
		}
	}
}
