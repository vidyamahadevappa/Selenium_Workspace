package javascript_programs;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

/* program for disabled text box*/
public class p1 {
	public static void main(String[] args) {
		/* sets the path for chromedriver.exe */
		System.setProperty("webdriver.chrome.driver", "./drivers/chromedriver.exe");
		/* opens chrome browser */
		WebDriver driver = new ChromeDriver();
		/* maximizes the browser */
		driver.manage().window().maximize();
		/* fetches the webpage and waits until the page is loaded */
		driver.get("file:///C:/Users/QSP-Mysore/Desktop/selenium7.html");
		/* identifies the texbox */
		WebElement textbox = driver.findElement(By.id("i1"));
		/* checks whether the textbox is enabled */
		System.out.println(textbox.isEnabled());
		/* converts the Object from WebDriver type to JavascriptExecutor type */
		JavascriptExecutor j=(JavascriptExecutor)driver;
		/* enters the data into disabled textbox */
		j.executeScript("document.getElementById('i1').value='selenium'");
		
	}
}
