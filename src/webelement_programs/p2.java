package webelement_programs;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
/* program for sendkeys()*/
public class p2 {
	public static void main(String[] args) {
		/* sets the path for chromedriver.exe */
		System.setProperty("webdriver.chrome.driver", "./drivers/chromedriver.exe");
		/* opens chrome browser */
		WebDriver driver = new ChromeDriver();
		/* maximizes the browser */
		driver.manage().window().maximize();
		/* fetches the webpage and waits until the page is loaded */
		driver.get("file:///C:/Users/QSP-Mysore/Desktop/selenium2.html");
		/* identifies the webelement with id=i1 */
		WebElement textBox = driver.findElement(By.id("i1"));
		/* enters the data into textbox */
		textBox.sendKeys("selenium is easy");
	}
}
