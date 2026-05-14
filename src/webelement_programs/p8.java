package webelement_programs;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
/* program for isSelected() */
public class p8 {
	public static void main(String[] args) {
		/* sets the path for chromedriver.exe */
		System.setProperty("webdriver.chrome.driver", "./drivers/chromedriver.exe");
		/* opens chrome browser */
		WebDriver driver = new ChromeDriver();
		/* maximizes the browser */
		driver.manage().window().maximize();
		/* fetches the webpage and waits until the page is loaded */
		driver.get("https://demo.actitime.com/login.do");
		/* identifies the checkbox */
		WebElement cb = driver.findElement(By.id("keepLoggedInCheckBox"));
		/* checks whether the checkbox is selected */
		System.out.println(cb.isSelected());
		/* selects the checkbox */
		cb.click();
		/* checks whether the checkbox is selected */
		System.out.println(cb.isSelected());
		System.out.println("--------------------------------------");
		
		/* identifies the username text box*/
		WebElement un = driver.findElement(By.name("username"));
		/* checks whether the textbox is enabled */
		System.out.println(un.isEnabled());
	}
}
