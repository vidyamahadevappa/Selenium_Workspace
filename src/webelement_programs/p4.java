package webelement_programs;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

/* program for getsize() */
public class p4 {

	public static void main(String[] args) {
		/* sets the path for chromedriver.exe */
		System.setProperty("webdriver.chrome.driver", "./drivers/chromedriver.exe");
		/* opens chrome browser */
		WebDriver driver = new ChromeDriver();
		/* maximizes the browser */
		driver.manage().window().maximize();
		/* fetches the webpage and waits until the page is loaded */
		driver.get("https://demo.actitime.com/login.do");
		/* identifies the username */
		WebElement un = driver.findElement(By.name("username"));
		/* identifies the password */
		WebElement pw = driver.findElement(By.name("pwd"));
		/* retrieves the height and width of username */
		int h1 = un.getSize().getHeight();
		int w1 = un.getSize().getWidth();
		/* retrieves the height and width of password */
		int h2 = pw.getSize().getHeight();
		int w2 = pw.getSize().getWidth();
		/* validates whether username and password are of same dimension */
		if (h1 == h2 && w1 == w2) {
			System.out.println("Pass:they are of same dimension");

		} else {
			System.out.println("fail:they are of diffrent dimension");
		}
	}
}
