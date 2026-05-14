package webelement_programs;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
/*program for cssSelector*/
public class p3 {
	public static void main(String[] args) {
		/* sets the path for chromedriver.exe */
		System.setProperty("webdriver.chrome.driver", "./drivers/chromedriver.exe");
		/* opens chrome browser */
		WebDriver driver = new ChromeDriver();
		/* maximizes the browser */
		driver.manage().window().maximize();
		/* fetches the webpage and waits until the page is loaded */
		driver.get("file:///C:/Users/QSP-Mysore/Desktop/selenium3.html");
		/*identifies the first textbox and enters the data*/
		driver.findElement(By.cssSelector("input[tabindex='1']")).sendKeys("java");
		/*identifies the second textbox and enters the data*/
		driver.findElement(By.cssSelector("input[tabindex='2']")).sendKeys("selenium");
	}
}
