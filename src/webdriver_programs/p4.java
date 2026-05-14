package webdriver_programs;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
/* program for navigate() */
public class p4 {

	public static void main(String[] args) {
		/* sets the path for chromedriver.exe */
		System.setProperty("webdriver.chrome.driver", 
				"./drivers/chromedriver.exe");
		/* opens chrome browser */
		WebDriver driver = new ChromeDriver();
		/* fetches the webpage and waits until the page is loaded */
		driver.get("www.facebook.com");	
		
		/*navigates to the specified url*/
		driver.navigate().to("https://www.flipkart.com");
		/* navigates backward */
		driver.navigate().back();
		/* navigates forward */
		driver.navigate().forward();
		/* refreshes the webpage */
		driver.navigate().refresh();
	}
       
}
