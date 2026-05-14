package javascript_programs;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

/* program for scrolling */
public class p2 {

	public static void main(String[] args) throws InterruptedException {
		/* sets the path for chromedriver.exe */
		System.setProperty("webdriver.chrome.driver", "./drivers/chromedriver.exe");
		/* opens chrome browser */
		WebDriver driver = new ChromeDriver();
		/* maximizes the browser */
		driver.manage().window().maximize();
		/* fetches the webpage and waits until the page is loaded */
		driver.get("https://www.actitime.com/");
		/* pauses for 3 sec*/
		Thread.sleep(3000);
		/* identifies the element Start with actiTIME for free */
		WebElement element = driver.findElement
				(By.xpath("//div[text()='Start with actiTIME for free']"));
		/* retrieves the x and y coordinates of the element */
		int x = element.getLocation().getX();		
		int y = element.getLocation().getY();
		System.out.println(x+","+y);
		
		/* converts the Object from WebDriver type to JavascriptExecutor type */
		JavascriptExecutor j=(JavascriptExecutor)driver;
		
		/* scrolls to the specified location */
		j.executeScript("window.scrollBy("+x+","+y+")");
		
	}
}
